package DSCoinPackage;

public class TransactionQueue {

  public Transaction firstTransaction;
  public Transaction lastTransaction;
  public int numTransactions;

  public void AddTransactions (Transaction transaction) {
    if(this.numTransactions==0){
      firstTransaction=transaction;
      lastTransaction=transaction;
      transaction.previous=null;
      transaction.next=null;
      numTransactions=numTransactions+1;
      
    }else{
      transaction.previous=lastTransaction;
      transaction.next=null;
      lastTransaction.next=transaction;
      lastTransaction=transaction;
      numTransactions=numTransactions+1;
    }
  }
  
  public Transaction RemoveTransaction () throws EmptyQueueException {
    if(this.numTransactions==0){
      throw new EmptyQueueException();
    }else if(this.numTransactions==1){
      Transaction temp=firstTransaction;
      firstTransaction=null;
      lastTransaction=null;
      numTransactions=numTransactions-1;
      
      return temp;
    }else{
      Transaction temp=firstTransaction;
      firstTransaction=firstTransaction.next;
      firstTransaction.previous=null;
      numTransactions=numTransactions-1;
      
      return temp;
    }
  }

  public int size() {
    return numTransactions;
  }
}
