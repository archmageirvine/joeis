package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242250 Least positive integer g &lt; prime(n) such that g, 2^g - 1 and (g-1)! are all primitive roots modulo prime(n), or 0 if such a number g does not exist.
 * @author Gregory Morse
 */
public class A242250 extends LambdaSequence {

  /** Construct the sequence. */
  public A242250() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).powerConditions(true, true, true)));
  }
}
