package irvine.oeis.a183;

import irvine.oeis.recur.KSumUlam;

/**
 * A183530 An Ulam-type sequence: a(n) = n if n&lt;=7; for n&gt;7, a(n) = least number &gt; a(n-1) which is a unique sum of 7 distinct earlier terms.
 * @author Gregory Morse
 */
public class A183530 extends KSumUlam {

  /** Construct the sequence. */
  public A183530() {
    super(7);
  }
}
