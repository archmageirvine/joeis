package irvine.oeis.a336;

import irvine.oeis.a098.A098550;

/**
 * A336957 The Enots Wolley sequence: the lexicographically earliest infinite sequence {a(n)} of distinct positive numbers such that, for n&gt;2, a(n) has a common factor with a(n-1) but not with a(n-2).
 * numbers such that, for n&gt;2, a(n) has a common factor with a(n-1) but not with a(n-2).
 * @author Gregory Morse
 */
public class A336957 extends A098550 {

  /** Construct the sequence. */
  public A336957() {
    super(Rule.PREVIOUS, 1, 2);
  }
}
