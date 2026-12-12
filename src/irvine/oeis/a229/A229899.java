package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229899 a(n) = |{0&lt;g&lt;p_n: g-1, g, g+1 are primitive roots mod p_n}|, where p_n denotes the n-th prime.
 * @author Gregory Morse
 */
public class A229899 extends LambdaSequence {

  /** Construct the sequence. */
  public A229899() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).triples()));
  }
}
