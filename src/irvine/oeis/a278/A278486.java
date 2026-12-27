package irvine.oeis.a278;

import irvine.oeis.FilterSequence;
import irvine.oeis.a276.A276573;

/**
 * A278486 Numbers that are one more than prime in A276573, the infinite trunk of least squares beanstalk.
 * @author Gregory Morse
 */
public class A278486 extends FilterSequence {

  /** Construct the sequence. */
  public A278486() {
    super(1, new A276573(), v -> v.subtract(1).isProbablePrime());
  }
}
