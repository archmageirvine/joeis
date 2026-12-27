package irvine.oeis.a374;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A374432 Row sums of A374433.
 * @author Gregory Morse
 */
public class A374432 extends RowSumSequence {

  /** Construct the sequence. */
  public A374432() {
    super(0, new A374433());
  }
}
