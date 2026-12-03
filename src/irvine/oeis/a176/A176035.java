package irvine.oeis.a176;

import irvine.oeis.DirectSequence;
import irvine.oeis.a006.A006881;
import irvine.oeis.a053.A053186;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A176035 Difference between product of two distinct primes and previous perfect square.
 * @author Gregory Morse
 */
public class A176035 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A176035() {
    super(1, DirectSequence.create(new A053186()), new A006881());
  }
}
