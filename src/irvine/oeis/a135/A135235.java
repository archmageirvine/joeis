package irvine.oeis.a135;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A135235 Numbers k such that k = s^phi(s) where s is sum of its digits.
 * @author Georg Fischer
 */
public class A135235 extends FiniteSequence {

  private static TreeSet<Z> build() {
    final TreeSet<Z> res = new TreeSet<>();
    // OEIS gives four solutions, including one too long for the displayed data.
    for (long s = 1; res.size() < 4; ++s) {
      final Z k = Z.valueOf(s).pow(Functions.PHI.l(s));
      if (Functions.DIGIT_SUM.l(k) == s) {
        res.add(k);
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A135235() {
    super(1, FINITE, build());
  }
}
