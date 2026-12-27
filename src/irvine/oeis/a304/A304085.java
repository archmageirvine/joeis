package irvine.oeis.a304;

import irvine.oeis.a052.A052330;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304085 Divisor-or-multiple permutation of natural numbers: a(n) = A052330(A304083(n)).
 * @author Gregory Morse
 */
public class A304085 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304085() {
    super(0, new A304083(), new A052330()::a);
  }
}
