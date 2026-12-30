package irvine.oeis.a320;

import irvine.oeis.recur.PrimeFactorPermutation;

/**
 * A320454 Lexicographically earliest sequence of distinct positive terms such that a(1) = 1, a(2) = 2, and for any n &gt; 2, the greatest prime factor of a(n) does not exceed the prime next to the greatest prime factor of a(n-1).
 * @author Gregory Morse
 */
public class A320454 extends PrimeFactorPermutation {

  /** Construct the sequence. */
  public A320454() {
    super(true, false);
  }
}
