package irvine.oeis.a129;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A129254 Numbers k such that both k and k+1 have at least one divisor of the form p^e with p&lt;=e, p prime.
 * @author Gregory Morse
 */
public class A129254 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A129254() {
    super(1, new A000027(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (p.compareTo(Z.valueOf(fs.getExponent(p))) <= 0) {
          return true;
        }
      }
      return false;
    });
  }
}
