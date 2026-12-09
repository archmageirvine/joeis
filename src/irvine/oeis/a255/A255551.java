package irvine.oeis.a255;

import irvine.oeis.LuckySieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A255551 Lucky / Unlucky array, shifted version, read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * A(3,1), ...
 * @author Gregory Morse
 */
public class A255551 extends LambdaArray {

  /** Construct the sequence. */
  public A255551() {
    this(new LuckySieve());
  }

  private A255551(final LuckySieve sieve) {
    super(2, 1, 1, -1, sieve::shiftedEntry);
  }
}
