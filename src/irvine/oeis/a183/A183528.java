package irvine.oeis.a183;

import irvine.oeis.recur.KSumUlam;

/**
 * A183528 An Ulam-type sequence: a(n) = n if n&lt;=5; for n&gt;5, a(n) = least number &gt; a(n-1) which is a unique sum of 5 distinct earlier terms.
 * @author Gregory Morse
 */
public class A183528 extends KSumUlam {

  /** Construct the sequence. */
  public A183528() {
    super(5);
  }
}
