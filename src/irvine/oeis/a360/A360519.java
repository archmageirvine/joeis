package irvine.oeis.a360;

import irvine.oeis.a098.A098550;

/**
 * A360519 Let C consist of 1 together with all numbers with at least two distinct prime factors; this is the lexicographically earliest infinite sequence {a(n)} of distinct elements of C such that, for n&gt;2, a(n) has a common factor with a(n-1) but not with a(n-2).
 * lexicographically earliest infinite sequence {a(n)} of distinct elements of C such that, for n&gt;2, a(n) has a
 * common factor with a(n-1) but not with a(n-2).
 * @author Gregory Morse
 */
public class A360519 extends A098550 {

  /** Construct the sequence. */
  public A360519() {
    super(Rule.PREVIOUS, 1, 6);
  }
}
