package irvine.oeis.a246;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048673;
import irvine.oeis.a135.A135141;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A246363 Permutation of natural numbers: a(n) = A135141(A048673(n)).
 * @author Gregory Morse
 */
public class A246363 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A246363() {
    super(1, DirectSequence.create(new A135141()), new A048673());
  }
}
