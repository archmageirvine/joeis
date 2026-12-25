package irvine.oeis.a199;

import irvine.oeis.recur.KSumUlam;

/**
 * A199162 a(1) = 1, a(2) = 6; for n&gt;2, a(n) = least number &gt; a(n-1) which is a unique sum of two distinct earlier terms.
 * @author Gregory Morse
 */
public class A199162 extends KSumUlam {

  /** Construct the sequence. */
  public A199162() {
    super(2, 6);
  }
}
