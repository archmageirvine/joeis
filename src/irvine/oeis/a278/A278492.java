package irvine.oeis.a278;

import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A278492 Square array where row n (n &gt;= 0) gives the numbers remaining after the n-th round of the Flavius sieve, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A278492 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A278492() {
    super(0, (n, k) -> A278482.index(n, k).add(1));
  }
}
