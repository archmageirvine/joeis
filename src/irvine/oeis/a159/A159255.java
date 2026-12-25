package irvine.oeis.a159;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A159255 Irregular triangle read by rows: row n gives expansion of (1-x+x^2)*(1+x)^n.
 * @author Gregory Morse
 */
public class A159255 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A159255() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {0, 1, -1}, {0, 2, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, -1}});
  }
}
