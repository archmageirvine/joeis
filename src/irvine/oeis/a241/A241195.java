package irvine.oeis.a241;

import irvine.oeis.DirectSequence;
import irvine.oeis.a006.A006093;
import irvine.oeis.a109.A109395;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A241195 Denominator of phi(prime(n)-1)/(prime(n)-1), where phi is Euler's totient function and prime(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A241195 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A241195() {
    super(1, DirectSequence.create(new A109395()), new A006093());
  }
}
