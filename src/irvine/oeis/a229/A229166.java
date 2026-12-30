package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A229166 Number of ordered ways to write n = x*(x+1)/2 + y with y*(y+1)/2 + 1 prime, where x and y are nonnegative integers.
 * @author Gregory Morse
 */
public class A229166 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A229166() {
    super(1, k -> Predicates.TRIANGULAR.is(k),
      m -> Predicates.PRIME.is(Functions.TRIANGULAR.l(m) + 1));
  }
}
