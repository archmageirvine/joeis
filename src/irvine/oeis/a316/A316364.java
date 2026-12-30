package irvine.oeis.a316;

import irvine.math.partition.FactorizationSubsets;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316364 Number of factorizations of n into factors &gt; 1 such that every distinct submultiset of the factors has a different average.
 * @author Gregory Morse
 */
public class A316364 extends LambdaSequence {

  /** Construct the sequence. */
  public A316364() {
    super(1, n -> FactorizationSubsets.distinct(Z.valueOf(n), true));
  }
}
