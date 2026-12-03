package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a064.A064216;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286459 Permuted compound filter: a(n) = A286458(A064216(n)).
 * @author Gregory Morse
 */
public class A286459 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286459() {
    super(1, DirectSequence.create(new A286458()), new A064216());
  }
}
