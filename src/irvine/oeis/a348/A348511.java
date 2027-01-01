package irvine.oeis.a348;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A348511 Numbers k for which 2k+1 can be obtained with successive prime shifts towards larger primes (by iterating A003961, starting from k).
 * @author Gregory Morse
 */
public class A348511 extends FilterSequence {

  private static boolean is(final Z n, final int delta, final PrimeShiftFactors shift) {
    final Z target = n.multiply2().add(delta);
    if (n.isOne()) {
      return target.isOne();
    }
    FactorSequence fs = Jaguar.factor(n);
    final FactorSequence end = Jaguar.factor(target);
    // Shifting preserves the ordered list of exponents.
    final Z[] a = fs.toZArray();
    final Z[] b = end.toZArray();
    if (a.length != b.length) {
      return false;
    }
    for (int k = 0; k < a.length; ++k) {
      if (fs.getExponent(a[k]) != end.getExponent(b[k])) {
        return false;
      }
    }
    if (a.length == 1) {
      return true;
    }
    while (fs.leastPrimeFactor().compareTo(b[0]) < 0) {
      fs = shift.shift(fs, 1);
    }
    return fs.product().equals(target);
  }

  private A348511(final int delta, final PrimeShiftFactors shift) {
    super(1, new A000027(), n -> is(n, delta, shift));
  }

  protected A348511(final int delta) {
    this(delta, new PrimeShiftFactors(false));
  }

  /** Construct the sequence. */
  public A348511() {
    this(1);
  }
}
