package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a064.A064216;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286372 a(n) = A286366(A064216(n)).
 * @author Gregory Morse
 */
public class A286372 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286372() {
    super(1, DirectSequence.create(new A286366()), new A064216());
  }
}
