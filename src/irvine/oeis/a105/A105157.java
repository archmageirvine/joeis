package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A105157 Row sums of the triangle A105160.
 * @author Gregory Morse
 */
public class A105157 extends LambdaSequence {

  /** Construct the sequence. */
  public A105157() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> (!Z.valueOf(n)
        .mod(Z.TWO).isZero() ? Functions.PRIME.z(Z.valueOf(n).add(1)) : Functions.PRIME.z(Z.valueOf(n)
        .subtract(1))).multiply(Functions.PRIME.z(k))));
  }
}
