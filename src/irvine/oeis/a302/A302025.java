package irvine.oeis.a302;

import irvine.oeis.DirectSequence;
import irvine.oeis.a250.A250245;
import irvine.oeis.a269.A269171;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A302025 Permutation of natural numbers mapping ordinary factorization to "Ludic factorization": a(1) = 1, a(2n) = 2*a(n), a(A003961(n)) = A269379(a(n)).
 * @author Gregory Morse
 */
public class A302025 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A302025() {
    super(1, DirectSequence.create(new A269171()), new A250245());
  }
}
