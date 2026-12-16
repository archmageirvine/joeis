package irvine.oeis.a095;

import irvine.oeis.FibonacciSymmetricSequence;

/**
 * A095309 Numbers such that both their binary and Zeckendorf representations are palindromic.
 * @author Gregory Morse
 */
public class A095309 extends FibonacciSymmetricSequence {

  /** Construct the sequence. */
  public A095309() {
    super(Type.PALINDROME, false, true);
  }
}
