package irvine.oeis.a179;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179765 Partial sums of -(A033999(A179762(n))).
 * @author Gregory Morse
 */
public class A179765 extends PartialSumSequence {

  /** Construct the sequence. */
  public A179765() {
    super(1, new SimpleTransformSequence(new A179762(), k -> k.multiply2().subtract(1)));
  }
}
