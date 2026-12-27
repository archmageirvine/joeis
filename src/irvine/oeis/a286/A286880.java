package irvine.oeis.a286;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A286880 Square array A(n,k), n&gt;=0, k&gt;=1, read by antidiagonals, where row n is the sum of n-th powers of unitary divisors of k (divisors d such that gcd(d, k/d) = 1).
 * @author Gregory Morse
 */
public class A286880 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A286880() {
    super(0, 0, DivisorCompanionRows::unitaryDiagonal);
  }
}
