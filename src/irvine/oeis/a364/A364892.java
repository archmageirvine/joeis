package irvine.oeis.a364;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A364892 Row sums of A364891.
 * @author Gregory Morse
 */
public class A364892 extends RowSumSequence {

  /** Construct the sequence. */
  public A364892() {
    super(1, new A364891());
  }
}
