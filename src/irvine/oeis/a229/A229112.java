package irvine.oeis.a229;

import irvine.oeis.a166.A166884;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A229112 Row sums of triangle A166884.
 * @author Gregory Morse
 */
public class A229112 extends RowSumSequence {

  /** Construct the sequence. */
  public A229112() {
    super(0, new A166884());
  }
}
