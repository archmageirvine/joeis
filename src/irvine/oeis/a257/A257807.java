package irvine.oeis.a257;

import irvine.oeis.PartialSumSequence;

/**
 * A257807 a(n) = number of odd numbers in range 0 .. n of A233271, the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A257807 extends PartialSumSequence {

  /** Construct the sequence. */
  public A257807() {
    super(0, new A257800());
  }
}
