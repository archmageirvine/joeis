package irvine.oeis.a276;

import irvine.oeis.a054.A054429;
import irvine.oeis.a267.A267112;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276442 Permutation of natural numbers: a(1) = 1; a(2n) = A088359(a(n)), a(2n+1) = A087686(1+a(n)), where A088359 &amp; A087686 = numbers that occur only once &amp; more than once in A004001.
 * @author Gregory Morse
 */
public class A276442 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276442() {
    super(1, new A267112(), new A054429());
  }
}
