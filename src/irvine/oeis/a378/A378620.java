package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A378620 Lesser prime index of twin primes with nonsquarefree mean.
 * @author Gregory Morse
 */
public class A378620 extends FilterSequence {

  /** Construct the sequence. */
  public A378620() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).add(2).equals(Functions.PRIME.z(n
        .add(1))) && (!Predicates.SQUARE_FREE.is(Functions.PRIME.z(n).add(1))));
  }
}
