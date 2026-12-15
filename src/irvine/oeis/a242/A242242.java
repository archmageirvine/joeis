package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242242 Least positive primitive root g &lt; prime(n) modulo prime(n) with 2^g - 1 also a primitive root modulo prime(n), or 0 if such a number g does not exist.
 * @author Gregory Morse
 */
public class A242242 extends LambdaSequence {

  /** Construct the sequence. */
  public A242242() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).powerConditions(true, true, false)));
  }
}
