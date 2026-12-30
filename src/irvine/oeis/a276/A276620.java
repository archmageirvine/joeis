package irvine.oeis.a276;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A276620 Square array A(row,col) = A276610(row,col+1) - A276610(row,col): the first differences of each row of array A276610, read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A276620 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A276620() {
    this(new LudicSieve());
  }

  private A276620(final LudicSieve sieve) {
    super(1, (r, c) -> sieve.a(r + 1, c + 1).subtract(sieve.a(r, c + 1))
      .subtract(sieve.a(r + 1, c)).add(sieve.a(r, c)));
  }
}
