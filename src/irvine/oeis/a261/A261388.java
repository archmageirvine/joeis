package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261388 a(n) is the length of the longest stretch of consecutive primitive roots of the multiplicative group modulo prime(n).
 * @author Gregory Morse
 */
public class A261388 extends LambdaSequence {

  /** Construct the sequence. */
  public A261388() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).longestRun()));
  }
}
