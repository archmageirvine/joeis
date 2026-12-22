package irvine.oeis.a361;

import irvine.oeis.a098.A098550;

/**
 * A361321 Lexicographically earliest infinite sequence of distinct elements of A000469 such that, for n &gt; 2, a(n) has a common factor with a(n-1) but not with a(n-2).
 * @author Gregory Morse
 */
public class A361321 extends A098550 {

  /** Construct the sequence. */
  public A361321() {
    super(Rule.PREVIOUS, true, 1, 6);
  }
}
