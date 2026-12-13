package irvine.oeis.a133;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a349.A349593;

/**
 * A133900 a(n) = period of the sequence {b(m), m&gt;=0}, defined by b(m):=binomial(m+n,n) mod n.
 * @author Gregory Morse
 */
public class A133900 extends LambdaSequence {

  /** Construct the sequence. */
  public A133900() {
    super(1, n -> A349593.period(n, n));
  }
}
