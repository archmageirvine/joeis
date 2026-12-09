package irvine.oeis.a255;

import irvine.oeis.base.BinaryBeanstalkSequence;

/**
 * A255056 Trunk of number-of-runs beanstalk: The unique infinite sequence such that a(n-1) = a(n) - number of runs in binary representation of a(n).
 * @author Gregory Morse
 */
public class A255056 extends BinaryBeanstalkSequence {

  /** Construct the sequence. */
  public A255056() {
    super(true, false);
  }
}
