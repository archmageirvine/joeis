package irvine.oeis.a183;

import irvine.oeis.recur.KSumUlam;

/**
 * A183531 An Ulam-type sequence: a(n) = n if n&lt;=8; for n&gt;8, a(n) = least number &gt; a(n-1) which is a unique sum of 8 distinct earlier terms.
 * @author Gregory Morse
 */
public class A183531 extends KSumUlam {

  /** Construct the sequence. */
  public A183531() {
    super(8);
  }
}
