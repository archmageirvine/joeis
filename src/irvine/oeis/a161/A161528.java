package irvine.oeis.a161;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.a035.A035187;

/**
 * A161528 Expansion of the q-series Sum_{n &gt;= 0} (-1)^nq^(n(n+1)/2)(1-q)(1-q^2)...(1-q^n)/((1-q^(n+1))(1-q^(n+2))...(1-q^(2n+1))).
 * @author Gregory Morse
 */
public class A161528 extends AffineSubsequence {

  /** Construct the sequence. */
  public A161528() {
    super(0, new A035187(), 5, 1);
  }
}
