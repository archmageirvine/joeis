package irvine.oeis.a260;

import irvine.oeis.CirculantPermanent;

/**
 * A260092 Number of permutations p of [n] with no fixed points and cyclic displacement of elements restricted by four: p(i)&lt;&gt;i and (i-p(i) mod n &lt;= 4 or p(i)-i mod n &lt;= 4).
 * @author Gregory Morse
 */
public class A260092 extends CirculantPermanent {

  /** Construct the sequence. */
  public A260092() {
    super(4);
  }
}
