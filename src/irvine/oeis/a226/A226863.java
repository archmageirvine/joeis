package irvine.oeis.a226;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A226863 Triangular numbers not divisible by lesser triangular numbers &gt; 1.
 * @author Gregory Morse
 */
public class A226863 extends FilterSequence {

  /** Construct the sequence. */
  public A226863() {
    super(1, new A000217(), n -> {
      if (n.compareTo(Z.ONE) <= 0) {
        return false;
      }
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && !d.equals(n) && Predicates.TRIANGULAR.is(d)) {
          return false;
        }
      }
      return true;
    });
  }
}
