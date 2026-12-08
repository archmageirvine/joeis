package irvine.oeis.a258;

import irvine.oeis.LuckySieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A258208 Transpose of array A258207 which gives the numbers remaining after the stage n of Lucky sieve.
 * @author Gregory Morse
 */
public class A258208 extends LambdaArray {

  /** Construct the sequence. */
  public A258208() {
    this(new LuckySieve());
  }

  private A258208(final LuckySieve sieve) {
    super(1, 1, 1, -1, (r, c) -> sieve.survivor(c, r));
  }
}
