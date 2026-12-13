package irvine.oeis.a179;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179766 Partial sums of -(A033999(A179763(n))).
 * @author Gregory Morse
 */
public class A179766 extends PartialSumSequence {

  /** Construct the sequence. */
  public A179766() {
    super(1, new SimpleTransformSequence(new A179763(), k -> k.multiply2().subtract(1)));
  }
}
