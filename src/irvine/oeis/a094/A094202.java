package irvine.oeis.a094;

import irvine.oeis.FibonacciSymmetricSequence;

/**
 * A094202 Integers k whose Zeckendorf representation A014417(k) is palindromic.
 * @author Gregory Morse
 */
public class A094202 extends FibonacciSymmetricSequence {

  /** Construct the sequence. */
  public A094202() {
    super(Type.PALINDROME, false, false);
  }
}
