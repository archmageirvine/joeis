package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A187650 Alternated cumulative sums of the (signless) central Stirling numbers of the first kind (A187646).
 * @author Gregory Morse
 */
public class A187650 extends LambdaSequence {

  /** Construct the sequence. */
  public A187650() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Z.valueOf(-1).pow(Z.valueOf(n).subtract(k))
        .multiply(Functions.STIRLING1.z(Z.TWO.multiply(k), Z.valueOf(k)).abs())));
  }
}
