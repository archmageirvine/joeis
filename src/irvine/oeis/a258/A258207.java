package irvine.oeis.a258;

import irvine.oeis.LuckySieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A258207 Square array: row n gives the numbers remaining after the stage n of Lucky sieve.
 * @author Gregory Morse
 */
public class A258207 extends LambdaArray {

  /** Construct the sequence. */
  public A258207() {
    this(new LuckySieve());
  }

  private A258207(final LuckySieve sieve) {
    super(1, 1, 1, -1, sieve::survivor);
  }
}
