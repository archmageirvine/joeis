package irvine.oeis.a322;

import irvine.oeis.base.StrongCoprimeStatistics.Rows;

/**
 * A322937 Triangular array in which the n-th row lists the primes strongly prime to n (in ascending order). For the empty rows n = 1, 2, 3, 4 and 6 we set by convention 0.
 * @author Gregory Morse
 */
public class A322937 extends Rows {

  /** Construct the sequence. */
  public A322937() {
    super(true);
  }
}
