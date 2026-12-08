package irvine.oeis.a255;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A255129 Transposed Ludic array.
 * @author Gregory Morse
 */
public class A255129 extends LambdaArray {

  /** Construct the sequence. */
  public A255129() {
    this(new LudicSieve());
  }

  private A255129(final LudicSieve sieve) {
    super(2, 1, 1, -1, (r, c) -> sieve.a(c, r));
  }
}
