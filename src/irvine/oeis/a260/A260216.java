package irvine.oeis.a260;

import irvine.oeis.CirculantPermanent;

/**
 * A260216 Number of permutations p of [n] with no fixed points and cyclic displacement of elements restricted by ten: p(i)&lt;&gt;i and (i-p(i) mod n &lt;= 10 or p(i)-i mod n &lt;= 10).
 * @author Gregory Morse
 */
public class A260216 extends CirculantPermanent {

  /** Construct the sequence. */
  public A260216() {
    super(10);
  }
}
