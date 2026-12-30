package irvine.oeis.a218;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A218613 Sizes of distinct new sidetrees ("tendrils", in the order of their appearance) that sprout along (A218787) the infinite trunk of beanstalk (A179016).
 * @author Gregory Morse
 */
public class A218613 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A218613() {
    super(1, DirectSequence.forceCreate(1, new A218786()), new A218611());
  }
}
