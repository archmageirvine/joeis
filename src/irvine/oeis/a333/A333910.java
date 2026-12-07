package irvine.oeis.a333;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A333910 Numbers k such that psi(k) is the sum of 2 squares, where psi is the Dedekind psi function (A001615).
 * @author Gregory Morse
 */
public class A333910 extends FilterSequence {

  /** Construct the sequence. */
  public A333910() {
    super(1, new A000027(), A333910::accept);
  }

  private static boolean accept(final Z n) {
    final FactorSequence fs = Jaguar.factor(Functions.DEDEKIND_PSI.z(n));
    for (final Z p : fs.toZArray()) {
      if (p.mod(4) == 3 && (fs.getExponent(p) & 1) != 0) {
        return false;
      }
    }
    return true;
  }
}
