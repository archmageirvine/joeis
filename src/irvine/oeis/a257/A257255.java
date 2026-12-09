package irvine.oeis.a257;

import irvine.oeis.LuckySieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A257255 Square array A(row,col) = A255545(row,col+1) - A255545(row,col): the first differences of each row of Lucky-Unlucky array.
 * Lucky-Unlucky array.
 * @author Gregory Morse
 */
public class A257255 extends LambdaArray {

  /** Construct the sequence. */
  public A257255() {
    this(new LuckySieve());
  }

  private A257255(final LuckySieve sieve) {
    super(1, 1, 1, -1, (r, c) -> sieve.entry(r, c + 1).subtract(sieve.entry(r, c)));
  }
}
