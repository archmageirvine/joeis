package irvine.oeis.a342;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A342476 Numbers m &gt; 1 such that W(m) &gt; W(k) for all 1 &lt; k &lt; m, where W(k) = omega(k)*log(log(k))/log(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A342476 extends FiniteSequence {

  /** Construct the sequence. */
  public A342476() {
    super(1, FINITE, new int[0]);
    CR best = CR.NEG_ONE;
    for (int n = 2; n <= 16; ++n) {
      final CR log = CR.valueOf(n).log();
      final CR value = log.log().multiply(Functions.OMEGA.i(n)).divide(log);
      if (value.compareTo(best) > 0) {
        best = value;
        add(Z.valueOf(n));
      }
    }
    // Beyond exp(e) the weight decreases, so only primorials can
    // set records. The global maximum occurs at the ninth primorial.
    for (int k = 3; k <= 9; ++k) {
      final Z n = Functions.PRIMORIAL_COUNT.z(k);
      final CR log = CR.valueOf(n).log();
      final CR value = log.log().multiply(k).divide(log);
      if (value.compareTo(best) > 0) {
        best = value;
        add(n);
      }
    }
  }
}
