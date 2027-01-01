package irvine.oeis.a341;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a003.A003961;

/**
 * A341611 Nonabundant numbers that are not primitive terms of A246282.
 * @author Gregory Morse
 */
public class A341611 extends FilterSequence {

  /** Construct the sequence. */
  public A341611() {
    super(1, new A000027(), n -> {
      if (!Predicates.ABUNDANT.is(n)) {
        final A003961 shift = new A003961();
        for (final Z p : Jaguar.factor(n).toZArray()) {
          final Z d = n.divide(p);
          if (shift.a(d).compareTo(d.multiply2()) > 0) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
