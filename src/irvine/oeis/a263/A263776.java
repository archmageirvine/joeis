package irvine.oeis.a263;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A263776 Triangle read by rows: T(n,k) (n&gt;=0, 0&lt;=k&lt;=A002620(n-1)) is the number of permutations of [n] with k nestings.
 * @author Gregory Morse
 */
public class A263776 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A263776() {
    super(0, Position.BETWEEN, ROWS);
  }
}
