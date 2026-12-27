package irvine.oeis.a135;

import irvine.oeis.a136.A136218;

/**
 * A135877 Triangle, read by rows of n(n+1)+1 terms, where row n+1 is generated from row n by inserting zeros at positions [(m+2)^2/4 - 1] for m=1..2n+2 and then taking partial sums from right to left, starting with a single 1 in row 0.
 * @author Gregory Morse
 */
public class A135877 extends A136218 {

  /** Construct the sequence. */
  public A135877() {
    super(m -> m * (m + 4) / 4, false);
  }
}
