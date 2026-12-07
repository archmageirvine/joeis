package irvine.oeis.a234;

import irvine.oeis.DirectSequence;
import irvine.oeis.a014.A014580;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A234750 Blue-code restricted to irreducible polynomials over GF(2): a(n) = A193231(A014580(n)).
 * @author Gregory Morse
 */
public class A234750 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A234750() {
    super(1, DirectSequence.create(new A193231()), new A014580());
  }
}
