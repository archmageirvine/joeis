package irvine.oeis.a260;

import irvine.oeis.CirculantPermanent;

/**
 * A260094 Number of permutations p of [n] with no fixed points and cyclic displacement of elements restricted by five: p(i)&lt;&gt;i and (i-p(i) mod n &lt;= 5 or p(i)-i mod n &lt;= 5).
 * @author Gregory Morse
 */
public class A260094 extends CirculantPermanent {

  /** Construct the sequence. */
  public A260094() {
    super(5);
  }
}
