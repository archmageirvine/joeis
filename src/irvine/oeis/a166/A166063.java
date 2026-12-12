package irvine.oeis.a166;

import irvine.oeis.a000.A000040;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A166063 23-rough numbers: positive integers that have no prime factors less than 23.
 * @author Gregory Morse
 */
public class A166063 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A166063() {
    super(1, new A000040().skip(8));
  }
}
