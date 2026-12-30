package irvine.oeis.a316;

import irvine.math.partition.FactorizationSubsets;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316365 Number of factorizations of n into factors &gt; 1 such that every distinct subset of the factors has a different sum.
 * @author Gregory Morse
 */
public class A316365 extends LambdaSequence {

  /** Construct the sequence. */
  public A316365() {
    super(1, n -> FactorizationSubsets.distinct(Z.valueOf(n), false));
  }
}
