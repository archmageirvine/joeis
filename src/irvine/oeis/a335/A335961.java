package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A335961 Alternating factorions: Numbers m such that m = S_af(m) = af(d_1)+af(d_2)+...+af(d_k) where d_1 d_2 ... d_n is the decimal expansion of m and af(m) = m!-(m-1)!+(m-2)!+...1! (alternating factorial) with af(0) = 0 (base 10).
 * @author Georg Fischer, Gregory Morse
 */
public class A335961 extends DigitWeightFixedPoints {

  protected A335961(final int zero) {
    super(10, d -> d == 0 ? zero : alternatingFactorial(d));
  }

  private static long alternatingFactorial(final int d) {
    return d == 1 ? 1 : Functions.FACTORIAL.l(d) - alternatingFactorial(d - 1);
  }

  /** Construct the sequence. */
  public A335961() {
    this(0);
  }
}
