package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * First occurrence of a digit string in the decimal expansion of an integer root.
 * The search for irrational roots presumes the requested string eventually occurs.
 * @author Gregory Morse
 */
public class RootDigitPosition extends LambdaSequence {

  /**
   * Find the first occurrence, omitting the decimal point and writing integral roots without a fractional part.
   * @param n radicand
   * @param degree root degree
   * @param target decimal digits to find
   * @return one-based position, or -1 for a missing string in an integer root
   */
  public static Z position(final long n, final int degree, final String target) {
    final Z value = Z.valueOf(n);
    final Z root = value.root(degree);
    if (root.pow(degree).equals(value)) {
      final int k = root.toString().indexOf(target);
      return k < 0 ? Z.NEG_ONE : Z.valueOf(k + 1);
    }
    // Taking the floor after scaling gives an exact prefix, including the integer part.
    for (long digits = 16; ; digits *= 2) {
      final Z prefix = Z.TEN.pow(digits * degree).multiply(value).root(degree);
      final int k = prefix.toString().indexOf(target);
      if (k >= 0) {
        return Z.valueOf(k + 1);
      }
    }
  }

  /**
   * Construct the sequence.
   * @param degree root degree
   * @param digit digit to find, or -1 to search for the radicand itself
   */
  protected RootDigitPosition(final int degree, final int digit) {
    super(0, n -> position(n, degree, digit < 0 ? n.toString() : String.valueOf(digit)));
  }
}
