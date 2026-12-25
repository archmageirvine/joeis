package irvine.oeis.a294;

import irvine.oeis.recur.ComplementaryPair;

/**
 * A294860 Solution of the equation a(n) = a(n-2) + b(n-2), where a( ) and b( ) are increasing sequences of positive integers such that every positive integer is in one of them and only one term is in both.
 * @author Gregory Morse
 */
public class A294860 extends ComplementaryPair {
  /** Construct the sequence. */
  public A294860() {
    super(new int[] {1, 2}, new int[] {3}, false, (n, v, b) -> v.apply(n - 2).add(b.apply(n - 2)));
  }
}
