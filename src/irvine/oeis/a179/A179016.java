package irvine.oeis.a179;

import irvine.oeis.base.BinaryBeanstalkSequence;

/**
 * A179016 The infinite trunk of binary beanstalk: The only infinite sequence such that a(n-1) = a(n) - number of 1's in binary representation of a(n).
 * @author Gregory Morse
 */
public class A179016 extends BinaryBeanstalkSequence {

  /** Construct the sequence. */
  public A179016() {
    super(false, false);
  }
}
