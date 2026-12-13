package irvine.oeis.a331;

import irvine.oeis.FibonacciSymmetricSequence;

/**
 * A331191 Numbers whose dual Zeckendorf representations (A104326) are palindromic.
 * @author Gregory Morse
 */
public class A331191 extends FibonacciSymmetricSequence {

  /** Construct the sequence. */
  public A331191() {
    super(Type.PALINDROME, true, false);
  }
}
