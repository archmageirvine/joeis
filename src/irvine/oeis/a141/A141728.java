package irvine.oeis.a141;

/**
 * A141728 Triangle read by rows T(n,k). Triangle elements are 0 and 1. Starting with 1 in the top add below a second row of (2n-1) elements (with n=2 -&gt; 3). Moving from left to right add 1 if the number of adjacent 1's is even or add 0 if it is odd. See example below.
 * @author Gregory Morse
 */
public class A141728 extends A141727 {

  /** Construct the sequence. */
  public A141728() {
    super(0, new A141734(), false, false);
  }
}
