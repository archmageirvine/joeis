package irvine.oeis.a381;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A381425 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where column k is the expansion of (1 + x/(1-x)^k)^k.
 * @author Gregory Morse
 */
public class A381425 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A381425() {
    super(0, k -> RING.pow(RING.add(RING.one(), RING.shift(RING.inverse(RING.pow(quadratic(-1, 0), k)), 1)), k));
  }
}
