package irvine.oeis.a257;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A257257 Square array A(row,col) = A255127(row,col+1) - A255127(row,col): the first differences of each row of Ludic array.
 * Ludic array.
 * @author Gregory Morse
 */
public class A257257 extends LambdaArray {

  /** Construct the sequence. */
  public A257257() {
    this(new LudicSieve());
  }

  private A257257(final LudicSieve sieve) {
    super(1, 1, 1, -1, (r, c) -> sieve.a(r, c + 1).subtract(sieve.a(r, c)));
  }
}
