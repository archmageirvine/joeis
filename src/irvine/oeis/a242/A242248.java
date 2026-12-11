package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242248 a(n) = |{0 &lt; g &lt; prime(n): g, 2^g - 1 and (g-1)! are all primitive roots modulo prime(n)}|.
 * @author Gregory Morse
 */
public class A242248 extends LambdaSequence {

  /** Construct the sequence. */
  public A242248() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).powerConditions(false, true, true)));
  }
}
