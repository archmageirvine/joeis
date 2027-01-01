package irvine.oeis.a177;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A177899 Nonsquarefree numbers in A000452.
 * @author Gregory Morse
 */
public class A177899 extends FilterSequence {

  /** Construct the sequence. */
  public A177899() {
    super(1, new A000027(), n -> {
      // Rankin's greedy set allows exactly the exponents with no ternary digit 2.
      final FactorSequence fs = Jaguar.factor(n);
      boolean squareFree = true;
      for (final Z p : fs.toZArray()) {
        int e = fs.getExponent(p);
        squareFree &= e == 1;
        while (e > 0) {
          if (e % 3 == 2) {
            return false;
          }
          e /= 3;
        }
      }
      return !squareFree;
    });
  }
}
