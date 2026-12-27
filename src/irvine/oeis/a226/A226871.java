package irvine.oeis.a226;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A226871 Triangle read by rows: row n gives the first q divisors d(1), d(2), ..., d(q) of A225110(n) such that Sum_{i = 1..q} 1/d(i) is an integer.
 * @author Gregory Morse
 */
public class A226871 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A226871() {
    super(1, 1, DivisorCompanionRows::reciprocalPrefix);
  }
}
