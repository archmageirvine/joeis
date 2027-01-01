package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A176548 Non-semiprimes whose reversal is a prime.
 * @author Gregory Morse
 */
public class A176548 extends FilterSequence {

  /** Construct the sequence. */
  public A176548() {
    super(1, new A000027(), k -> !Predicates.SEMIPRIME.is(k) && Functions.REVERSE.z(k).isProbablePrime());
  }
}
