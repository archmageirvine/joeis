package irvine.oeis.a260;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260717 Square array: row n gives the numbers remaining before the stage n of Ludic sieve.
 * @author Gregory Morse
 */
public class A260717 extends LambdaArray {

  /** Construct the sequence. */
  public A260717() {
    this(new LudicSieve());
  }

  private A260717(final LudicSieve sieve) {
    super(1, 1, 1, -1, sieve::survivor);
  }
}
