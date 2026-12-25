package irvine.oeis.a296;

import irvine.oeis.recur.ComplementaryPair;

/**
 * A296215 Solution of the complementary equation a(n) = a(1)*b(n-2) + a(2)*b(n-3) + ... + a(n-1)*b(0), where a(0) = 1, a(1) = 3, b(0) = 2, and (a(n)) and (b(n)) are increasing complementary sequences.
 * @author Gregory Morse
 */
public class A296215 extends ComplementaryPair {
  /** Construct the sequence. */
  public A296215() {
    super(1, 3, 2, 1, 0, 0);
  }
}
