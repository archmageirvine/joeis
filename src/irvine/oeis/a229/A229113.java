package irvine.oeis.a229;

import irvine.oeis.a166.A166890;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A229113 Row sums of triangle A166890.
 * @author Gregory Morse
 */
public class A229113 extends RowSumSequence {

  /** Construct the sequence. */
  public A229113() {
    super(0, new A166890());
  }
}
