package irvine.oeis.a278;

import irvine.oeis.a008.A008683;
import irvine.oeis.a276.A276573;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278513 M\u00f6bius function mu applied to the n-th term of the infinite trunk of least squares beanstalk: a(n) = A008683(A276573(n)).
 * @author Gregory Morse
 */
public class A278513 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278513() {
    super(1, new A008683(), new A276573());
  }
}
