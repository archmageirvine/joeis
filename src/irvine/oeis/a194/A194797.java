package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A194797 Imbalance of the sum of parts of all partitions of n.
 * @author Gregory Morse
 */
public class A194797 extends LambdaSequence {

  /** Construct the sequence. */
  public A194797() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Z.valueOf(-1).pow(Z.valueOf(k).subtract(1)).multiply(k)
        .multiply(Functions.PARTITIONS.z(k).subtract(Functions.PARTITIONS.z(Z.valueOf(k).subtract(1))))));
  }
}
