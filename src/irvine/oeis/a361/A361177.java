package irvine.oeis.a361;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A361177 Exponentially powerful numbers: numbers whose exponents in their canonical prime factorization are all powerful numbers (A001694).
 * powerful numbers (A001694).
 * @author Gregory Morse
 */
public class A361177 extends FilterSequence {

  /** Construct the sequence. */
  public A361177() {
    super(1, new A000027(), n -> PowerfulNumberUtils.allExponents(n, Predicates.SQUAREFUL::is));
  }
}
