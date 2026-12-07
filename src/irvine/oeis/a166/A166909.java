package irvine.oeis.a166;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A166909 Row sums of triangle A166905.
 * @author Gregory Morse
 */
public class A166909 extends RowSumSequence {

  /** Construct the sequence. */
  public A166909() {
    super(0, new A166905());
  }
}
