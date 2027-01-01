package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A349758 Nobly abundant numbers: numbers k such that both d(k) = A000005(k) and sigma(k) = A000203(k) are abundant numbers (A005101).
 * @author Gregory Morse
 */
public class A349758 extends FilterSequence {

  /** Construct the sequence. */
  public A349758() {
    super(1, new A000027(), n -> Predicates.ABUNDANT.is(Functions.SIGMA0.z(n)) && Predicates.ABUNDANT.is(Functions.SIGMA1.z(n)));
  }
}
