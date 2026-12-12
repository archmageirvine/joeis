package irvine.oeis.a276;

import irvine.oeis.a054.A054429;
import irvine.oeis.a267.A267111;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276441 Permutation of natural numbers: a(1) = 1, a(A087686(1+n)) = 1 + 2*a(n), a(A088359(n)) = 2*a(n), where A088359 &amp; A087686 = numbers that occur only once &amp; more than once in A004001.
 * @author Gregory Morse
 */
public class A276441 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276441() {
    super(1, new A054429(), new A267111());
  }
}
