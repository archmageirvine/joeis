package irvine.oeis.a141;

/**
 * A141743 Triangle read by rows T(n,k). Triangle elements are 0 and 1. Starting with 0 in the top add below a second row of (2n-1) elements (with n=2 -&gt; 3). Moving from left to right add 0 if the number of adjacent 1's is odd or add 1 if it is even or null. See example below.
 * @author Gregory Morse
 */
public class A141743 extends A141727 {

  /** Construct the sequence. */
  public A141743() {
    super(0, new A141746(), false, false);
  }
}
