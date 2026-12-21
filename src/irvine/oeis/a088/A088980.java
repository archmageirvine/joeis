package irvine.oeis.a088;

import irvine.oeis.PrependSequence;

/**
 * A088980 G.f.: 1 + x + Sum_{n &gt;= 1} ( x^(2^n)/ ((1+x^(2^(n-1)))*Product_{j=0..n-1} (1-x^(2^j)) ) ).
 * @author Sean A. Irvine
 */
public class A088980 extends PrependSequence {

  /** Construct the sequence. */
  public A088980() {
    super(0, new A088931().skip(2), 1, 1);
  }
}
