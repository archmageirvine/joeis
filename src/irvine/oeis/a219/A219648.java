package irvine.oeis.a219;

import irvine.oeis.FibonacciBeanstalkTrunk;

/**
 * A219648 The infinite trunk of Zeckendorf beanstalk. The only infinite sequence such that a(n-1) = a(n) - number of 1's in Zeckendorf representation of a(n).
 * @author Gregory Morse
 */
public class A219648 extends FibonacciBeanstalkTrunk {

  /** Construct the sequence. */
  public A219648() {
    super(false);
  }
}
