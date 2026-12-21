package irvine.oeis.a260;

import irvine.oeis.CirculantPermanent;

/**
 * A260091 Number of permutations p of [n] with no fixed points and cyclic displacement of elements restricted by seven: p(i)&lt;&gt;i and (i-p(i) mod n &lt;= 7 or p(i)-i mod n &lt;= 7).
 * @author Gregory Morse
 */
public class A260091 extends CirculantPermanent {

  /** Construct the sequence. */
  public A260091() {
    super(7);
  }
}
