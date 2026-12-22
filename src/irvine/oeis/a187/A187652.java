package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A187652 Alternated binomial cumulative sums of the (signless) central Stirling numbers of the first kind (A187646).
 * @author Gregory Morse
 */
public class A187652 extends LambdaSequence {

  /** Construct the sequence. */
  public A187652() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Z.valueOf(-1).pow(Z.valueOf(n).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Functions.STIRLING1.z(Z.TWO
        .multiply(k), Z.valueOf(k)).abs())));
  }
}
