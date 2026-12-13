package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A351534 Odd numbers for which sigma(k) is congruent to 2 modulo 4 and the 3-adic valuation of k is one larger than the 3-adic valuation of sigma(k).
 * @author Gregory Morse
 */
public class A351534 extends FilterSequence {

  private static boolean matches(final Z n, final int difference) {
    final Z s = Functions.SIGMA1.z(n);
    return s.mod(4) == 2 && Functions.VALUATION.i(n, 3) - Functions.VALUATION.i(s, 3) == difference;
  }

  /**
   * Select odd numbers by sigma modulo four and a difference of valuations.
   * @param difference n's 3-adic valuation less sigma(n)'s valuation
   */
  protected A351534(final int difference) {
    super(1, new A005408(), n -> matches(n, difference));
  }

  /** Construct the sequence. */
  public A351534() {
    this(1);
  }
}
