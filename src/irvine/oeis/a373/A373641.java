package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A373641 The number of positive n-digit integers whose digit product is n.
 * @author Gregory Morse
 */
public class A373641 extends LambdaSequence {

  /** Construct the sequence. */
  public A373641() {
    super(1, DigitMultisetSelector::countLengthProduct);
  }
}
