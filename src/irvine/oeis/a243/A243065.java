package irvine.oeis.a243;

import irvine.oeis.DirectSequence;
import irvine.oeis.a064.A064216;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A243065 Permutation of natural numbers, the odd bisection of A241909 halved; equally, a composition of A064216 and A241909: a(n) = A241909(A064216(n)).
 * @author Gregory Morse
 */
public class A243065 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A243065() {
    super(1, DirectSequence.create(new A241909()), new A064216());
  }
}
