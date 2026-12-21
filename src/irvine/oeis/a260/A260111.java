package irvine.oeis.a260;

import irvine.oeis.CirculantPermanent;

/**
 * A260111 Number of permutations p of [n] with no fixed points and cyclic displacement of elements restricted by six: p(i)&lt;&gt;i and (i-p(i) mod n &lt;= 6 or p(i)-i mod n &lt;= 6).
 * @author Gregory Morse
 */
public class A260111 extends CirculantPermanent {

  /** Construct the sequence. */
  public A260111() {
    super(6);
  }
}
