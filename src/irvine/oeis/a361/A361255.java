package irvine.oeis.a361;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A361255 Triangle read by rows: row n lists the exponential unitary divisors of n.
 * @author Gregory Morse
 */
public class A361255 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A361255() {
    super(1, 1, n -> exponentRows(n, true));
  }
}
