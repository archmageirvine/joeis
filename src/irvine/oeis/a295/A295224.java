package irvine.oeis.a295;

import irvine.oeis.PolygonDissectionSequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A295224 Array read by antidiagonals: T(n,k) = number of nonequivalent dissections of a polygon into n k-gons by nonintersecting diagonals up to rotation (k &gt;= 3).
 * nonintersecting diagonals up to rotation (k &gt;= 3).
 * @author Gregory Morse
 */
public class A295224 extends LambdaArray {

  /** Construct the sequence. */
  public A295224() {
    super(1, (n, k) -> PolygonDissectionSequence.count(k + 3, n + 1, PolygonDissectionSequence.Mode.ORIENTED));
  }
}
