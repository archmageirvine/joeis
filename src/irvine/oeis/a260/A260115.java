package irvine.oeis.a260;

import irvine.oeis.CirculantPermanent;

/**
 * A260115 Number of permutations p of [n] with no fixed points and cyclic displacement of elements restricted by eight: p(i)&lt;&gt;i and (i-p(i) mod n &lt;= 8 or p(i)-i mod n &lt;= 8).
 * @author Gregory Morse
 */
public class A260115 extends CirculantPermanent {

  /** Construct the sequence. */
  public A260115() {
    super(8);
  }
}
