package irvine.oeis.a296;

import irvine.oeis.recur.ComplementaryPair;

/**
 * A296217 Solution of the complementary equation a(n) = a(1)*b(n-2) + a(2)*b(n-3) + ... + a(n-1)*b(0), where a(0) = 1, a(1) = 2, b(0) = 3, and (a(n)) and (b(n)) are increasing complementary sequences.
 * @author Gregory Morse
 */
public class A296217 extends ComplementaryPair {
  /** Construct the sequence. */
  public A296217() {
    super(1, 2, 3, 1, 0, 0);
  }
}
