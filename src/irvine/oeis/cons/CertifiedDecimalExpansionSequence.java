package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Decimal digits of a real greater than one, certified in blocks.
 * @author Gregory Morse
 */
public class CertifiedDecimalExpansionSequence extends DecimalExpansionSequence {

  private int mDigits = 0;
  private int mIndex = 0;
  private String mPrefix = "";

  /**
   * Construct the expansion.
   * @param x real value greater than one and not a terminating decimal
   */
  public CertifiedDecimalExpansionSequence(final CR x) {
    super(1, x);
  }

  @Override
  public Z next() {
    if (mIndex == mPrefix.length()) {
      mDigits = Math.max(32, mDigits + mDigits / 2);
      final Z tens = Z.TEN.pow(mDigits);
      for (int bits = tens.bitLength() + 16; ; bits += 32) {
        final Z x = getCR().getApprox(-bits);
        final Z lo = x.subtract(1).multiply(tens).shiftRight(bits);
        final Z hi = x.add(1).multiply(tens).shiftRight(bits);
        if (lo.equals(hi)) {
          mPrefix = lo.toString();
          break;
        }
      }
    }
    return Z.valueOf(mPrefix.charAt(mIndex++) - '0');
  }
}
