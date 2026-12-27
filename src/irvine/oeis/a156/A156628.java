package irvine.oeis.a156;

import irvine.oeis.a136.A136217;

/**
 * A156628 Square array, read by antidiagonals, where row n+1 is generated from row n by first removing terms in row n at positions 0 and {(m+1)*(m+2)/2-2, m&gt;0} and then taking partial sums, starting with all 1's in row 0.
 * @author Gregory Morse
 */
public class A156628 extends A136217 {

  /** Construct the sequence. */
  public A156628() {
    super(m -> m == 0 ? 0 : (m + 1) * (m + 2) / 2 - 2);
  }
}
