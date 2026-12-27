package irvine.oeis.a135;

import irvine.oeis.a136.A136217;

/**
 * A135876 Square array, read by antidiagonals, where row n+1 is generated from row n by first removing terms at positions [(m+2)^2/4 - 1] for m&gt;=0 and then taking partial sums, starting with all 1's in row 0.
 * @author Gregory Morse
 */
public class A135876 extends A136217 {

  /** Construct the sequence. */
  public A135876() {
    super(m -> m * (m + 4) / 4);
  }
}
