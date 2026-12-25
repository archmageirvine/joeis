package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A095423 Number of proper T_0-covers of an n-set.
 * @author Gregory Morse
 */
public class A095423 extends LambdaSequence {

  /** Construct the sequence. */
  public A095423() {
    super(1, n -> Integers.SINGLETON.sum(0, n, k -> Functions.STIRLING1.z(n + 1, k + 1)
      .multiply2().subtract(Functions.STIRLING1.z(n, k)).shiftLeft(Z.TWO.pow(k).subtract(1).intValueExact())).divide2());
  }
}
