package irvine.oeis.a241;

import irvine.oeis.DirectSequence;
import irvine.oeis.a006.A006093;
import irvine.oeis.a076.A076512;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A241194 Numerator of phi(p-1)/(p-1), where phi is Euler's totient function and p = prime(n).
 * @author Gregory Morse
 */
public class A241194 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A241194() {
    super(1, DirectSequence.create(new A076512()), new A006093());
  }
}
