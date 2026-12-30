package irvine.oeis.a250;

import irvine.oeis.a007.A007775;
import irvine.oeis.a064.A064989;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A250475 Permutation of natural numbers: a(n) = A249824(A249825(n)).
 * @author Gregory Morse
 */
public class A250475 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A250475() {
    this(new A064989());
  }

  private A250475(final A064989 shift) {
    // The prime shifts cancel except for one downward step. The result
    // is coprime to 6, so its one-based rank is 1 + floor(x / 3).
    super(1, new A007775(), (n, v) -> shift.a(v).divide(3).add(1));
  }
}
