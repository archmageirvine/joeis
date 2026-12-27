package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A173132 Numbers k with the property that both the sum of the even digits of k^2 and the sum of the odd digits of k^2 are squares.
 * @author Gregory Morse
 */
public class A173132 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A173132() {
    super(1, 0, n -> {
      final Z square = Z.valueOf(n).square();
      final long total = Functions.DIGIT_SUM.l(10, square);
      final long difference = DecimalDigitParity.sumDifference(square);
      return Z.valueOf((total + difference) / 2).isSquare() && Z.valueOf((total - difference) / 2).isSquare();
    });
  }
}
