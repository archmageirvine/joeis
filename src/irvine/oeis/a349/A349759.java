package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A349759 Nobly deficient numbers: numbers k such that both d(k) = A000005(k) and sigma(k) = A000203(k) are deficient numbers (A005100).
 * @author Gregory Morse
 */
public class A349759 extends FilterSequence {

  /** Construct the sequence. */
  public A349759() {
    super(1, new A000027(), n -> Predicates.DEFICIENT.is(Functions.SIGMA0.z(n)) && Predicates.DEFICIENT.is(Functions.SIGMA1.z(n)));
  }
}
