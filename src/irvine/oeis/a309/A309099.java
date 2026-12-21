package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309099 Number of partitions of n avoiding the partition (4,3,1).
 * @author Gregory Morse
 */
public class A309099 extends LambdaSequence {

  /** Construct the sequence. */
  public A309099() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Integers.SINGLETON.sum(1, n, i -> Z.valueOf(n).subtract(i)
        .add(1).multiply(Functions.SIGMA0.z(i))).subtract(Z.valueOf(n).subtract(1).multiply(n)));
  }
}
