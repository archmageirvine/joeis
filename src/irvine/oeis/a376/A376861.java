package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A376861 Numbers with a composite number of prime factors and a composite number of distinct prime factors.
 * @author Gregory Morse
 */
public class A376861 extends FilterSequence {

  /** Construct the sequence. */
  public A376861() {
    super(1, new A000027(), k -> Predicates.COMPOSITE.is(Functions.OMEGA.z(k)) && Predicates.COMPOSITE.is(Functions.BIG_OMEGA.z(k)));
  }
}
