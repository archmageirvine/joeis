package irvine.oeis.a392;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a393.A393434;

/**
 * A392317 Partial sums of A393434.
 * @author Gregory Morse
 */
public class A392317 extends PartialSumSequence {

  /** Construct the sequence. */
  public A392317() {
    super(0, new A393434());
  }
}
