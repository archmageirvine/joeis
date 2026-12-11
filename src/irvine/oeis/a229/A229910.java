package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229910 a(n) = |{0 &lt; g &lt; prime(n): both g and g + g^{-1} are primitive roots modulo prime(n)}|, where g^{-1} is the inverse of g modulo prime(n).
 * @author Gregory Morse
 */
public class A229910 extends LambdaSequence {

  /** Construct the sequence. */
  public A229910() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).inverseSums()));
  }
}
