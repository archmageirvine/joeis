package irvine.oeis.a348;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A348445 Irregular triangle read by rows: T(n,k) (n &gt;= 0) is the number of ways of selecting k objects from n objects arranged on a line with no two selected objects having unit separation (i.e. having exactly one object between them).
 * @author Gregory Morse
 */
public class A348445 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A348445() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {1, 1, 1}, {2, 1, 1}, {2, 2, 1}, {3, 2, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {3, 1, -1}, {4, 2, -1}});
  }
}
