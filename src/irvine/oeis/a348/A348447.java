package irvine.oeis.a348;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A348447 Irregular triangle read by rows: T(n,k) (n &gt;= 0) is the number of ways of selecting k objects from n objects arranged in a circle with no two selected objects having unit separation (i.e. having exactly one object between them).
 * @author Gregory Morse
 */
public class A348447 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A348447() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {1, 1, 1}, {2, 1, 1}, {2, 2, 1}, {3, 2, -1}, {4, 2, 2}, {5, 2, -2}, {5, 3, -2}, {6, 3, -2}, {6, 4, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {3, 1, -1}, {4, 2, -1}});
  }
}
