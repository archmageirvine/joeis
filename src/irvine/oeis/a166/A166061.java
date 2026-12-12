package irvine.oeis.a166;

import irvine.oeis.a000.A000040;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A166061 19-rough numbers: positive integers that have no prime factors less than 19.
 * @author Gregory Morse
 */
public class A166061 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A166061() {
    super(1, new A000040().skip(7));
  }
}
