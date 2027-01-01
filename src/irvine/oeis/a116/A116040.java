package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A116040 n+phi(n)+phi(phi(n)) is a triangular number.
 * @author Gregory Morse
 */
public class A116040 extends FilterSequence {

  /** Construct the sequence. */
  public A116040() {
    super(1, new A000027(), n -> {
      final Z t = Functions.PHI.z(n);
      return Predicates.TRIANGULAR.is(n.add(t).add(Functions.PHI.z(t)));
    });
  }
}
