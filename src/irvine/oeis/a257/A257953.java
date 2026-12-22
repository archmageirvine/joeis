package irvine.oeis.a257;

import irvine.oeis.CirculantPermanent;

/**
 * A257953 Number of permutations p of [n] with no fixed points and cyclic displacement of elements restricted by nine: p(i)&lt;&gt;i and (i-p(i) mod n &lt;= 9 or p(i)-i mod n &lt;= 9).
 * @author Gregory Morse
 */
public class A257953 extends CirculantPermanent {

  /** Construct the sequence. */
  public A257953() {
    super(9);
  }
}
