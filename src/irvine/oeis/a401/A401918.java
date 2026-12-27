package irvine.oeis.a401;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A401918 Numbers k for which  A347395(k) is even, where A347395 is the Dirichlet convolution of Liouville's lambda (A008836) with A342001.
 * @author Gregory Morse
 */
public class A401918 extends FilterSequence {

  private static boolean evenConvolution(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    // Modulo 2, the Liouville factor in every summand is 1.
    // On even divisors the reduced derivative has parity v_2; on odd
    // divisors it has the parity of the total number of prime factors.
    int total = (fs.getExponent(Z.TWO) + 1) / 2;
    int oddExponents = 0;
    int oddContribution = 0;
    for (final Z p : fs.toZArray()) {
      if (p.isOdd()) {
        final int e = fs.getExponent(p);
        if ((e & 1) == 0) {
          total += e / 2;
        } else {
          ++oddExponents;
          oddContribution = (e + 1) / 2;
        }
      }
    }
    return oddExponents > 1 || ((oddExponents == 0 ? total : oddContribution) & 1) == 0;
  }

  /** Construct the sequence. */
  public A401918() {
    super(1, new A000027(), A401918::evenConvolution);
  }
}
