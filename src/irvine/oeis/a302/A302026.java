package irvine.oeis.a302;

import irvine.oeis.DirectSequence;
import irvine.oeis.a250.A250246;
import irvine.oeis.a269.A269172;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A302026 Permutation of natural numbers mapping "Ludic factorization" to ordinary factorization: a(1) = 1, a(2n) = 2*a(n), a(A269379(n)) = A003961(a(n)).
 * @author Gregory Morse
 */
public class A302026 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A302026() {
    super(1, DirectSequence.create(new A250246()), new A269172());
  }
}
