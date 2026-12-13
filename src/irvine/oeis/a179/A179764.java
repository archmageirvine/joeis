package irvine.oeis.a179;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179764 Partial sums of -(A033999(A179761(n))).
 * @author Gregory Morse
 */
public class A179764 extends PartialSumSequence {

  /** Construct the sequence. */
  public A179764() {
    super(1, new SimpleTransformSequence(new A179761(), k -> k.multiply2().subtract(1)));
  }
}
