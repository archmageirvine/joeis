package irvine.oeis.a268;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A268817 Permutation of nonnegative integers: a(n) = A268717(A268717(n)).
 * @author Gregory Morse
 */
public class A268817 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A268817() {
    super(0, DirectSequence.create(new A268717()), new A268717());
  }
}
