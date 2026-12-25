package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006995;

/**
 * A364378 Numbers whose representation in Jacobsthal greedy base (A265747) is palindromic.
 * @author Gregory Morse
 */
public class A364378 extends Sequence1 {

  private final A006995 mPalindromes = new A006995();
  private boolean mInsertTwo = false;

  @Override
  public Z next() {
    if (mInsertTwo) {
      mInsertTwo = false;
      return Z.TWO;
    }
    final Z palindrome = mPalindromes.next();
    mInsertTwo = palindrome.equals(Z.ONE);
    // Any binary word is a valid Jacobsthal word. A digit 2 requires
    // every lower digit to be zero, so 2 can only occur alone in a palindrome.
    Z sum = Z.ZERO;
    for (int k = 0; k < palindrome.bitLength(); ++k) {
      if (palindrome.testBit(k)) {
        sum = sum.add(Functions.JACOBSTHAL.z(k + 2));
      }
    }
    return sum;
  }
}
