package irvine.oeis.a242;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A242593 Triangular array read by rows: T(n,k) is the number of length n words on {B,G} that contain exactly k occurrences of the contiguous substrings BGB or GBG.  The substrings are allowed to overlap; n&gt;=0, 0&lt;=k&lt;=max(n-2,0).
 * @author Gregory Morse
 */
public class A242593 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A242593() {
    super(0, 0, 0, n -> Math.max(0, n - 2),
      new int[][] {{0, 0, 1}, {1, 0, 1}, {1, 1, -1}, {2, 0, 1}, {2, 1, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, -1}, {2, 0, -1}, {2, 1, 1}});
  }
}
