package irvine.oeis.a161;

import irvine.oeis.triangle.DivisorRows;

/**
 * A161904 Array read by rows in which row n list the divisors of n, but if n is a square then the square root of n appears repeated. Also, the divisors appear as pairs (a,b), where a &lt;= b, such that a*b = n.
 * @author Gregory Morse
 */
public class A161904 extends DivisorRows {

  /** Construct the sequence. */
  public A161904() {
    super(1, 1, n -> alternate(repeatRoot(divisors(n))));
  }
}
