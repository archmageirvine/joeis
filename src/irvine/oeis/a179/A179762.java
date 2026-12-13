package irvine.oeis.a179;

import irvine.oeis.a122.A122246;
import irvine.oeis.base.DigitSequence;

/**
 * A179762 Binary expansions of A122245 (A122246) concatenated together to a single binary sequence, so that from each term of A122245, the most significant bits come before the least significant bits.
 * @author Gregory Morse
 */
public class A179762 extends DigitSequence {

  /** Construct the sequence. */
  public A179762() {
    super(new A122246());
  }
}
