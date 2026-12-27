package irvine.oeis.a133;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A133995 Irregular array read by rows: n-th row contains (in numerical order) the positive integers &lt;= n which are neither divisors of n nor are coprime to n. A 0 is put into row n if there are no such integers.
 * @author Gregory Morse
 */
public class A133995 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A133995() {
    super(1, 1, DivisorCompanionRows::neither);
  }
}
