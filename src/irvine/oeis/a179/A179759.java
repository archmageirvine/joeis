package irvine.oeis.a179;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179759 Partial sums of -(A033999(A179758(n))).
 * @author Gregory Morse
 */
public class A179759 extends PartialSumSequence {

  /** Construct the sequence. */
  public A179759() {
    super(1, new SimpleTransformSequence(new A179758(), k -> k.multiply2().subtract(1)));
  }
}
