package irvine.oeis.a255;

import irvine.oeis.LuckySieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A255545 Lucky / Unlucky array: Each row starts with n-th lucky number, followed by all unlucky numbers removed at stage n of the sieve.
 * stage n of the sieve.
 * @author Gregory Morse
 */
public class A255545 extends LambdaArray {

  /** Construct the sequence. */
  public A255545() {
    this(new LuckySieve());
  }

  private A255545(final LuckySieve sieve) {
    super(1, 1, 1, -1, sieve::entry);
  }
}
