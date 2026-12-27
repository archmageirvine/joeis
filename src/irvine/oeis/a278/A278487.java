package irvine.oeis.a278;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278487 Primes p such that p+1 is in A276573, the infinite trunk of least squares beanstalk.
 * @author Gregory Morse
 */
public class A278487 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278487() {
    super(1, new A278486(), v -> v.subtract(1));
  }
}
