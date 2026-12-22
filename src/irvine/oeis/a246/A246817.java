package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A246817 Possible number of trailing zeros in hyperfactorials (A002109).
 * @author Gregory Morse
 */
public class A246817 extends LambdaSequence {

  /** Construct the sequence. */
  public A246817() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).multiply(5).longValueExact(),
        k -> Functions.VALUATION.z(Z.valueOf(k), Z.FIVE).multiply(k)));
  }
}
