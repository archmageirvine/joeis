package irvine.oeis.a243;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048673;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A243066 Permutation of natural numbers, the even bisection of A241909 incremented by one and halved; equally, a composition of A241909 and A048673: a(n) = A048673(A241909(n)).
 * @author Gregory Morse
 */
public class A243066 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A243066() {
    super(1, DirectSequence.create(new A048673()), new A241909());
  }
}
