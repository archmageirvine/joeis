package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A263984 Least composite primitive root of n-th prime.
 * @author Gregory Morse
 */
public class A263984 extends LambdaSequence {

  /** Construct the sequence. */
  public A263984() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).leastComposite()));
  }
}
