package irvine.oeis.a371;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371733 Maximal length of a factorization of n into factors &gt; 1 all having the same sum of prime indices.
 * @author Gregory Morse
 */
public class A371733 extends LambdaSequence {

  /** Construct the sequence. */
  public A371733() {
    super(1, n -> EqualPrimeIndexWeight.maxLength(Z.valueOf(n)));
  }
}
