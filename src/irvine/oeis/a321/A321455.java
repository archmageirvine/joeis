package irvine.oeis.a321;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321455 Number of ways to factor n into factors &gt; 1 all having the same sum of prime indices.
 * @author Gregory Morse
 */
public class A321455 extends LambdaSequence {

  /** Construct the sequence. */
  public A321455() {
    super(1, n -> EqualPrimeIndexWeight.count(Z.valueOf(n)));
  }
}
