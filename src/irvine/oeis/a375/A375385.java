package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A375385 Triangular numbers that are emirpimes.
 * @author Gregory Morse
 */
public class A375385 extends FilterSequence {

  /** Construct the sequence. */
  public A375385() {
    super(1, new A000217(), n -> {
      final Z r = Functions.REVERSE.z(n);
      return !n.equals(r) && Predicates.SEMIPRIME.is(n) && Predicates.SEMIPRIME.is(r);
    });
  }
}
