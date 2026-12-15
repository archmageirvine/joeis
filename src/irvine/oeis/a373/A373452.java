package irvine.oeis.a373;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A373452 Number of (binary) heaps of length n whose element set equals [k] (for some k &lt;= n).
 * @author Gregory Morse
 */
public class A373452 extends RowSumSequence {

  /** Construct the sequence. */
  public A373452() {
    super(new A373451());
  }
}
