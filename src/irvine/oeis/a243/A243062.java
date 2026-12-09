package irvine.oeis.a243;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048673;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A243062 Permutation of natural numbers, a composition of A048673 and A241909: a(n) = A241909(A048673(n)).
 * @author Gregory Morse
 */
public class A243062 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A243062() {
    super(1, DirectSequence.create(new A241909()), new A048673());
  }
}
