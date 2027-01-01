package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001597;

/**
 * A175050 Positive integers n where both n and the number of divisors of n are perfect powers. (Both n and d(n) are elements of A001597.).
 * @author Gregory Morse
 */
public class A175050 extends FilterSequence {

  /** Construct the sequence. */
  public A175050() {
    super(1, new A001597(), n -> n.isOne() || Predicates.POWER.is(Functions.SIGMA0.z(n)));
  }
}
