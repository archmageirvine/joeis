package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175454 a(n) = number of divisors of n(n+1) that divide neither n nor n+1.
 * @author Gregory Morse
 */
public class A175454 extends LambdaSequence {

  /** Construct the sequence. */
  public A175454() {
    super(1, n ->
      Functions.SIGMA0.z(n).subtract(1).multiply(Functions.SIGMA0.z(Z.valueOf(n).add(1)).subtract(1)));
  }
}
