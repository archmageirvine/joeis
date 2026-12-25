package irvine.oeis.a183;

import irvine.oeis.recur.KSumUlam;

/**
 * A183529 An Ulam-type sequence: a(n) = n if n&lt;=6; for n&gt;6, a(n) = least number &gt; a(n-1) which is a unique sum of 6 distinct earlier terms.
 * @author Gregory Morse
 */
public class A183529 extends KSumUlam {

  /** Construct the sequence. */
  public A183529() {
    super(6);
  }
}
