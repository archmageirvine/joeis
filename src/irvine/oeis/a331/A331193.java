package irvine.oeis.a331;

import irvine.oeis.FibonacciSymmetricSequence;

/**
 * A331193 Numbers whose binary and dual Zeckendorf representations are both palindromic.
 * @author Gregory Morse
 */
public class A331193 extends FibonacciSymmetricSequence {

  /** Construct the sequence. */
  public A331193() {
    super(Type.PALINDROME, true, true);
  }
}
