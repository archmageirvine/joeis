package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A116015 n+sigma(n)+sigma(sigma(n)) is a triangular number.
 * @author Gregory Morse
 */
public class A116015 extends FilterSequence {

  /** Construct the sequence. */
  public A116015() {
    super(1, new A000027(), n -> {
      final Z t = Functions.SIGMA1.z(n);
      return Predicates.TRIANGULAR.is(n.add(t).add(Functions.SIGMA1.z(t)));
    });
  }
}
