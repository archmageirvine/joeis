package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A114985 Numbers whose sum of distinct prime factors is semiprime.
 * @author Gregory Morse
 */
public class A114985 extends FilterSequence {

  /** Construct the sequence. */
  public A114985() {
    super(1, new A000027(), k -> Predicates.SEMIPRIME.is(Functions.SOPF.z(k)));
  }
}
