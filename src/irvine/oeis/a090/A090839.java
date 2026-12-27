package irvine.oeis.a090;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090839 Numbers k such that 6*k+1, 6*k+7, 6*k+13, 6*k+19 are consecutive primes.
 * @author Gregory Morse
 */
public class A090839 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A090839() {
    super(1, new A090837(), p -> p.divide(6));
  }
}
