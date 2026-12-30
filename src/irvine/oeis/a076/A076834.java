package irvine.oeis.a076;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A076834 Number of inequivalent projective binary linear [n,k] codes of any dimension k &lt;= n. Also the number of simple binary matroids on n points.
 * @author Gregory Morse
 */
public class A076834 extends RowSumSequence {

  /** Construct the sequence. */
  public A076834() {
    super(1, new A076833());
  }
}
