package irvine.oeis.a347;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A347323 Replace each nonzero digit d of n by (n mod d).
 * @author Gregory Morse
 */
public class A347323 extends LambdaSequence {

  /** Construct the sequence. */
  public A347323() {
    super(0, n -> DigitEdits.edit(n, c -> c == '0' ? c : (int) (n % (c - '0')) + '0'));
  }
}
