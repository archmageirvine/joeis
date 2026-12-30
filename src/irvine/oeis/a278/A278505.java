package irvine.oeis.a278;

import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A278505 Square array constructed from Flavius sieve: Each row n (n &gt;= 1) starts with A000960(n), followed by all numbers removed at the stage n of the sieve.
 * @author Gregory Morse
 */
public class A278505 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A278505() {
    super(1, (n, k) -> k == 1 ? A278482.index(n - 1, n - 1).add(1) : A278507.removed(n, k - 1));
  }
}
