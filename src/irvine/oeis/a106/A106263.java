package irvine.oeis.a106;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A106263 Row sums of number triangle A106262.
 * @author Gregory Morse
 */
public class A106263 extends RowSumSequence {

  /** Construct the sequence. */
  public A106263() {
    super(0, new A106262());
  }
}
