package irvine.oeis.a334;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A334377 Irregular triangle read by rows: T(n,k) is the number of partitions of k into distinct parts p such that 2 &lt;= p &lt;= n.
 * @author Gregory Morse
 */
public class A334377 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A334377() {
    super(2, 2, n -> product(2, n, RING::onePlusXToTheN));
  }
}
