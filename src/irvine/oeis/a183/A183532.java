package irvine.oeis.a183;

import irvine.oeis.recur.KSumUlam;

/**
 * A183532 An Ulam-type sequence: a(n) = n if n&lt;=9; for n&gt;9, a(n) = least number &gt; a(n-1) which is a unique sum of 9 distinct earlier terms.
 * @author Gregory Morse
 */
public class A183532 extends KSumUlam {

  /** Construct the sequence. */
  public A183532() {
    super(9);
  }
}
