package irvine.oeis.a360;

import irvine.oeis.a220.A220886;

/**
 * A360693 Number T(n,k) of sets of n words of length n over binary alphabet where the first letter occurs k times; triangle T(n,k), n&gt;=0, n-signum(n)&lt;=k&lt;=n*(n-1)+signum(n), read by rows.
 * @author Gregory Morse
 */
public class A360693 extends A220886 {

  /** Construct the sequence. */
  public A360693() {
    super(true);
  }
}
