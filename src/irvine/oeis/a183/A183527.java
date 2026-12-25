package irvine.oeis.a183;

import irvine.oeis.recur.KSumUlam;

/**
 * A183527 An Ulam-type sequence: a(n) = n if n&lt;=4; for n&gt;4, a(n) = least number &gt; a(n-1) which is a unique sum of 4 distinct earlier terms.
 * @author Gregory Morse
 */
public class A183527 extends KSumUlam {

  /** Construct the sequence. */
  public A183527() {
    super(4);
  }
}
