package irvine.oeis.a161;

import irvine.oeis.triangle.DivisorRows;

/**
 * A161901 Array read by rows in which row n lists the divisors of n, but if n is a square then the square root of n appears twice.
 * @author Gregory Morse
 */
public class A161901 extends DivisorRows {

  /** Construct the sequence. */
  public A161901() {
    super(1, 1, n -> repeatRoot(divisors(n)));
  }
}
