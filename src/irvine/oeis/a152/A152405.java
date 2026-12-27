package irvine.oeis.a152;

import irvine.oeis.a136.A136217;

/**
 * A152405 Square array, read by antidiagonals, where row n+1 is generated from row n by first removing terms in row n at positions {m*(m+1)/2, m&gt;=0} and then taking partial sums, starting with all 1's in row 0.
 * @author Gregory Morse
 */
public class A152405 extends A136217 {

  /** Construct the sequence. */
  public A152405() {
    super(m -> m * (m + 1) / 2);
  }
}
