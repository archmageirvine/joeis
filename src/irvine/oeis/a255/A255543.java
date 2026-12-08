package irvine.oeis.a255;

import irvine.oeis.LuckySieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A255543 Unlucky array: Row n consists of unlucky numbers removed at the stage n of Lucky sieve.
 * @author Gregory Morse
 */
public class A255543 extends LambdaArray {

  /** Construct the sequence. */
  public A255543() {
    this(new LuckySieve());
  }

  private A255543(final LuckySieve sieve) {
    super(1, 1, 1, -1, sieve::removal);
  }
}
