package irvine.oeis.a295;

import irvine.oeis.PolygonDissectionSequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A295222 Array read by antidiagonals: T(n,k) is the number of nonequivalent dissections of a polygon into n k-gons by nonintersecting diagonals rooted at a cell up to rotation (k &gt;= 3).
 * by nonintersecting diagonals rooted at a cell up to rotation (k &gt;= 3).
 * @author Gregory Morse
 */
public class A295222 extends LambdaArray {

  /** Construct the sequence. */
  public A295222() {
    super(1, (n, k) -> PolygonDissectionSequence.count(k + 3, n + 1, PolygonDissectionSequence.Mode.ROOTED_ORIENTED));
  }
}
