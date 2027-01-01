package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A117837 Smaller of two consecutive prime numbers with the same digital product.
 * @author Gregory Morse
 */
public class A117837 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    return Functions.DIGIT_PRODUCT.z(mTerms[mCix]).equals(Functions.DIGIT_PRODUCT.z(mTerms[(mCix + 1) & mMask]));
  }
}
