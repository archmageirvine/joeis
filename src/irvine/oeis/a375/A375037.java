package irvine.oeis.a375;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A375037 Irregular triangle read by rows T(n,k), n &gt;= 1, k &gt;= 1, in which row n lists the divisors of n but every middle divisor is replaced with zero.
 * @author Gregory Morse
 */
public class A375037 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A375037() {
    super(1, 1, DivisorCompanionRows::middleZeros);
  }
}
