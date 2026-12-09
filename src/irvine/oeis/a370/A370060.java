package irvine.oeis.a370;

import irvine.oeis.PolygonDissectionSequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A370060 Array read by antidiagonals: T(n,k) is the number of achiral dissections of a polygon into n k-gons by nonintersecting diagonals rooted at a cell, n &gt;= 1, k &gt;= 3.
 * nonintersecting diagonals rooted at a cell, n &gt;= 1, k &gt;= 3.
 * @author Gregory Morse
 */
public class A370060 extends LambdaArray {

  /** Construct the sequence. */
  public A370060() {
    super(1, (n, k) -> PolygonDissectionSequence.count(k + 3, n + 1, PolygonDissectionSequence.Mode.ROOTED_ACHIRAL));
  }
}
