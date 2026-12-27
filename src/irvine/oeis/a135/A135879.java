package irvine.oeis.a135;

import irvine.oeis.a136.A136218;

/**
 * A135879 Triangle, read by rows of A135901(n) terms, where row n+1 is generated from row n by inserting zeros at positions [(m+3)^2/4 - 2], as m=0,1,2,3,... and then taking partial sums from right to left, starting with a single 1 in row 0.
 * @author Gregory Morse
 */
public class A135879 extends A136218 {

  /** Construct the sequence. */
  public A135879() {
    super(m -> (m * (m + 6) + 1) / 4, false);
  }
}
