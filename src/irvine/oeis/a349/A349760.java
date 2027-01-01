package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A349760 Numbers k such that d(k) = A000005(k), sigma(k) = A000203(k) and phi(k) = A000010(k) are all abundant numbers (A005101).
 * @author Gregory Morse
 */
public class A349760 extends FilterSequence {

  /** Construct the sequence. */
  public A349760() {
    super(1, new A349758(), n -> Predicates.ABUNDANT.is(Functions.PHI.z(n)));
  }
}
