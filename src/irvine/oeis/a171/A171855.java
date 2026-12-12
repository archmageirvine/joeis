package irvine.oeis.a171;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A171855 Triangle read by rows: T(n,k) is the number of binary words of length n that have no pair of adjacent 1's and have k subwords 0000 (n&gt;=0; k=0 for n=0,1,2; 0&lt;=k&lt;=n-3 for n&gt;=3).
 * @author Gregory Morse
 */
public class A171855 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A171855() {
    super(0, 0, 2, n -> Math.max(0, n - 3), "11", "0000");
  }
}
