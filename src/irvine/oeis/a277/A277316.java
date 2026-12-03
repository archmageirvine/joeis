package irvine.oeis.a277;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a260.A260443;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A277316 Prime-factorization representation of the prime-th Stern-polynomial: a(n) = A260443(A000040(n)).
 * @author Gregory Morse
 */
public class A277316 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A277316() {
    super(1, DirectSequence.create(new A260443()), new A000040());
  }
}
