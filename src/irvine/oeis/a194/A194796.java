package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A194796 Imbalance of the number of parts of all partitions of n.
 * @author Gregory Morse
 */
public class A194796 extends LambdaSequence {

  /** Construct the sequence. */
  public A194796() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Z.NEG_ONE.pow(Z.valueOf(k).subtract(1))
        .multiply(Functions.SIGMA0.z(k).subtract(1).add(Integers.SINGLETON.sum(1, Z.valueOf(k)
        .subtract(1).longValueExact(), j -> Functions.SIGMA0.z(j).subtract(1)
        .multiply(Functions.PARTITIONS.z(Z.valueOf(k).subtract(j))
        .subtract(Functions.PARTITIONS.z(Z.valueOf(k).subtract(j).subtract(1)))))))));
  }
}
