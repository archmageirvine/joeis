package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A280512 Index sequence of the Thue-Morse sequence (A010060, using offset 1) as a reverse block-fractal sequence.
 * @author Gregory Morse
 */
public class A280512 extends Sequence1 {

  private final StringBuilder mWord = new StringBuilder();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    // Prefixes of length 4^k are palindromes, so the first one
    // covering n already contains the reversed prefix as a suffix.
    long limit = 1;
    while (limit < mN) {
      limit *= 4;
    }
    while (mWord.length() < limit) {
      mWord.append(Functions.THUE_MORSE.i(mWord.length()));
    }
    return Z.valueOf(mWord.indexOf(new StringBuilder(mWord.substring(0, mN)).reverse().toString()) + 1);
  }
}
