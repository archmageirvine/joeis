package irvine.oeis.a276;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A276610 Square array A(row,col) = A255127(row+1,col) - A255127(row,col): the first differences of each column of Ludic array, read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * Ludic array, read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A276610 extends LambdaArray {

  /** Construct the sequence. */
  public A276610() {
    this(new LudicSieve());
  }

  private A276610(final LudicSieve sieve) {
    super(1, 1, 1, -1, (r, c) -> sieve.a(r + 1, c).subtract(sieve.a(r, c)));
  }
}
