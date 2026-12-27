package irvine.oeis.a278;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a276.A276573;

/**
 * A278485 Positions of numbers that are one more than a prime in A276573, the infinite trunk of least squares beanstalk.
 * @author Gregory Morse
 */
public class A278485 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A278485() {
    super(1, 0, new A276573(), v -> v.subtract(1).isProbablePrime());
  }
}
