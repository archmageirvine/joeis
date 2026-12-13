package irvine.oeis.a351;

import irvine.oeis.LambdaSequence;

/**
 * A351657 Period of the Fibonacci n-step sequence mod n.
 * @author Gregory Morse
 */
public class A351657 extends LambdaSequence {

  /** Construct the sequence. */
  public A351657() {
    super(1, n -> A351889.period(Math.toIntExact(n), n));
  }
}
