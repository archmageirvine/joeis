package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A268616 Least squarefree primitive root of the n-th prime.
 * @author Gregory Morse
 */
public class A268616 extends LambdaSequence {

  /** Construct the sequence. */
  public A268616() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).leastSquarefree()));
  }
}
