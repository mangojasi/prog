class IntList {

    private class ListCell {
        int content;
        ListCell next;

        ListCell(int x, ListCell n) {
            this.content = x;
            this.next = n;
        }
    }

    public ListCell head;

    public IntList() {
        head = null;
    }

    public void addFirst(int x) {   // neues element als neuer Listenanfang
        head = new ListCell(x, head);
    }

    public Integer getFirst() {     // Wert zurückgeben oder null, wenn leer
        if (head == null) {
            return null;
        }
        return head.content;
    }

    public boolean dropFirst() {    // mit weiterschiebung von head entfernen
        if (head == null) {
            return false;
        }
        head = head.next;
        return true;
    }

    public void addLast(int x) {    // am ende der liste element anhängen
        if (head == null) {
            head = new ListCell(x, null);
            return;
        }
        ListCell c = head;
        while (c.next != null) {
            c = c.next;
        }
        c.next = new ListCell(x, null);
    }

    public Integer getLast() {      // bis zum ende laufen und den wert zurückgeben
        if (head == null) {
            return null;
        }
        ListCell c = head;
        while (c.next != null) {
            c = c.next;
        }
        return c.content;
    }

    public boolean dropLast() {     // bis vorletzte zeile und den nächsten auf null
        if (head == null) {
            return false;
        }
        if (head.next == null) {
            head = null;
            return true;
        }
        ListCell c = head;
        while (c.next.next != null) {
            c = c.next;
        }
        c.next = null;
        return true;
    }

    public void remove(int x) {     // alle x am anfang, den rest skippen
        // remove all list elements where content is equal to x
        ListCell c = head;

        while (c != null && c.content == x) {
            head = c = c.next;
        }
        if (c == null) {
            return;
        }
        while (c.next != null) {
            if (c.next.content == x) {
                c.next = c.next.next;
            } else {
                c = c.next;
            }
        }
    }

    public boolean contains(int x) {       // überprüfen ob x vorkommt
        for (ListCell c = head; c != null; c = c.next) {
            if (c.content == x) {
                return true;
            }
        }
        return false;
    }

    public int size() {     // anzahl der zeilen
        int count = 0;
        ListCell c = head;
        while (c != null) {
            count++;
            c = c.next;
        }
        return count;
    }

    boolean isEmpty() {     // überprüfung ob liste leer ist
        return head == null;
    }

    @Override
    public String toString() {      // damit es als String rauskommt
        if (head == null){
            return "[]";
        }
        String numbers =  "" + head.content;
        ListCell c = head.next;
        while (c != null) {
            numbers += ", ";
            numbers += c.content;
            c = c.next;
        }
        return "[" + numbers + "]";
    }
   public class Iterator {      // geht die Liste durch
        private ListCell cursor;

        private Iterator(ListCell start) {
            cursor = start;
        }
        public boolean hasNext() {      // überprüfen ob noch ein element kommt
            return cursor != null;
       }
        public int next() {      // gibt den jetzigen wert und geht dann weiter
            int currentContent = cursor.content;
            cursor = cursor.next;
            return currentContent;
        }
   }
   public Iterator iterator() {     // iterator ab listenanfang
        return new Iterator(head);
   }
}