package irvine.oeis.a257;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A257258 Square array A(row,col) = (1/2) * (A255127(row,col+1) - A255127(row,col)): half of the first differences of each row of Ludic array.
 * of each row of Ludic array.
 * @author Gregory Morse
 */
public class A257258 extends LambdaArray {

  /** Construct the sequence. */
  public A257258() {
    this(new LudicSieve());
  }

  private A257258(final LudicSieve sieve) {
    super(1, 1, 1, -1, (r, c) -> sieve.a(r, c + 1).subtract(sieve.a(r, c)).divide2());
  }
}
