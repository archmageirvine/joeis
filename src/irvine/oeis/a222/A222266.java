package irvine.oeis.a222;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A222266 Irregular triangle which lists the bi-unitary divisors of n in row n.
 * @author Gregory Morse
 */
public class A222266 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A222266() {
    super(1, 1, n -> exponentRows(n, false));
  }
}
