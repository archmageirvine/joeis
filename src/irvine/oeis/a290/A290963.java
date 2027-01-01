package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A290963 Primes p such that sum of digits of p^3 is semiprime.
 * @author Gregory Morse
 */
public class A290963 extends FilterSequence {

  /** Construct the sequence. */
  public A290963() {
    super(1, new A000040(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_SUM.z(n.pow(3))));
  }
}
