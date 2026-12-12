package irvine.oeis.a166;

import irvine.oeis.a045.A045410;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A166104 Natural numbers whose prime factors are all congruent to 3 or 5 mod 6 (i.e., are in the sequence A045410).
 * @author Gregory Morse
 */
public class A166104 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A166104() {
    super(1, new A045410());
  }
}
