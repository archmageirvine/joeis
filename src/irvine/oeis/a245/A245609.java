package irvine.oeis.a245;

import irvine.oeis.DirectSequence;
import irvine.oeis.a064.A064216;
import irvine.oeis.a244.A244319;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A245609 Permutation of natural numbers: a(n) = A244319(A064216(n)).
 * @author Gregory Morse
 */
public class A245609 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A245609() {
    super(1, DirectSequence.create(new A244319()), new A064216());
  }
}
