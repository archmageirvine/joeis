package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A162501 Lexicographically earliest permutation of the natural numbers such that in decimal representation the initial digit for each term is equal to the last nonzero digit of its predecessor; a(1)=1.
 * @author Gregory Morse
 */
public class A162501 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A162501() {
    super(1);
  }

  @Override
  protected int allowedDigits() {
    Z n = previous();
    if (n == null) {
      return ALL_DIGITS;
    }
    while (n.mod(10) == 0) {
      n = n.divide(10);
    }
    return 1 << n.mod(10);
  }
}
