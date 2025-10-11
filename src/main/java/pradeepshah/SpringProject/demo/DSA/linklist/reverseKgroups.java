package pradeepshah.SpringProject.demo.DSA.linklist;

import org.springframework.boot.SpringApplication;
import pradeepshah.SpringProject.demo.Config.LoggerConfig;



public class reverseKgroups {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

    static ListNode groupsReverse( ListNode head, int k){
         ListNode dummy = new  ListNode(0);
        dummy.next = head;
         ListNode prevEnd = dummy;
        while(true){
             ListNode kthNode = kthNode(prevEnd, k);
            if(kthNode == null) break;
            ListNode nextStart = kthNode.next;

             ListNode prev = nextStart;
             ListNode curr = prevEnd.next;;
            while(curr!=nextStart){
                 ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }
             ListNode prevHead = prevEnd.next;
            prevEnd.next = kthNode;
            prevEnd = prevHead;
        }
        return dummy.next;
    }

    static  ListNode kthNode( ListNode curr, int k){
        while(curr!=null && k>0){
            curr = curr.next;
            k--;
        }
        return curr;
    }

    public static void main(String[] args)  {
        LoggerConfig logger  = LoggerConfig.getLoggerInstance();
        // 1->3->5->7,9,11,2
        // response 3->1->7->5->11->9->2



        //

    }


}
