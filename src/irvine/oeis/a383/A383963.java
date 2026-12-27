package irvine.oeis.a383;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A383963 Irregular triangle read by rows: T(n,k) is the sum of the k-th pair of conjugate divisors of n. If n is a square then the central term in the row n is equal to 2*sqrt(n), with n &gt;= 1, 1 &lt;= k &lt;= A000005(n).
 * @author Gregory Morse
 */
public class A383963 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A383963() {
    super(1, 1, DivisorCompanionRows::conjugateSums);
  }
}
