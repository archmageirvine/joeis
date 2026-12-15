package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Iterate the decimal digit product until a single digit is reached.
 * @author Gregory Morse
 */
public class DigitProductTrajectory extends FiniteSequence {

  private static List<Z> trajectory(long n) {
    final List<Z> res = new ArrayList<>();
    res.add(Z.valueOf(n));
    while (n >= 10) {
      n = Functions.DIGIT_PRODUCT.l(n);
      res.add(Z.valueOf(n));
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param start starting number
   */
  public DigitProductTrajectory(final long start) {
    super(1, FINITE, trajectory(start));
  }
}
