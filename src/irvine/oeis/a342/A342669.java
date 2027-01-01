package irvine.oeis.a342;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A342669 Even numbers which are either primitively nondeficient (A006039), or become such after applying prime shift A003961 some number of times to them.
 * @author Gregory Morse
 */
public class A342669 extends FilterNumberSequence {

  private static boolean is(final long n, final PrimeShiftFactors shift) {
    FactorSequence fs = Jaguar.factor(n);
    while (fs.sigma().compareTo(fs.product().multiply2()) >= 0) {
      final FactorSequence next = shift.shift(fs, 1);
      // The abundancy index strictly decreases under the prime shift.
      if (next.sigma().compareTo(next.product().multiply2()) < 0) {
        final Z m = fs.product();
        for (final Z p : fs.toZArray()) {
          if (!Predicates.DEFICIENT.is(m.divide(p))) {
            return false;
          }
        }
        return true;
      }
      fs = next;
    }
    return false;
  }

  private A342669(final PrimeShiftFactors shift) {
    super(1, 2, 2, n -> is(n, shift));
  }

  /** Construct the sequence. */
  public A342669() {
    this(new PrimeShiftFactors(false));
  }
}
