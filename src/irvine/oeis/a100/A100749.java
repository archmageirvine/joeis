package irvine.oeis.a100;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A100749 Triangle read by rows: T(n,k)=number of 231- and 312-avoiding permutations of [n] having k fixed points.
 * @author Gregory Morse
 */
public class A100749 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A100749() {
    super(0, 0, 0, n -> n,
      new int[][] {{0, 0, 1}, {2, 0, -1}},
      new int[][] {{0, 0, 1}, {1, 1, -1}, {2, 0, -2}});
  }
}
