package irvine.oeis.a393;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a390.A390314;

/**
 * A393436 Partial sums of A390314.
 * @author Gregory Morse
 */
public class A393436 extends PartialSumSequence {

  /** Construct the sequence. */
  public A393436() {
    super(1, new A390314());
  }
}
