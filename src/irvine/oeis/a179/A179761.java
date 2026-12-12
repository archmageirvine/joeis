package irvine.oeis.a179;

import irvine.oeis.a122.A122243;
import irvine.oeis.base.DigitSequence;

/**
 * A179761 Binary expansions of A122242 (A122243) concatenated together to a single binary sequence, so that from each term of A122242, the most significant bits come before the least significant bits.
 * @author Gregory Morse
 */
public class A179761 extends DigitSequence {

  /** Construct the sequence. */
  public A179761() {
    super(new A122243());
  }
}
