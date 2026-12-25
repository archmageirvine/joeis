package irvine.oeis.a183;

import irvine.oeis.recur.KSumUlam;

/**
 * A183533 An Ulam-type sequence: a(n) = n if n&lt;=10; for n&gt;10, a(n) = least number &gt; a(n-1) which is a unique sum of 10 distinct earlier terms.
 * @author Gregory Morse
 */
public class A183533 extends KSumUlam {

  /** Construct the sequence. */
  public A183533() {
    super(10);
  }
}
