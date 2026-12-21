package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340493 Sequence whose partial sums give A340492.
 * @author Gregory Morse
 */
public class A340493 extends LambdaSequence {

  /** Construct the sequence. */
  public A340493() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ONE : Functions.PARTITIONS.z(n).multiply(Integers.SINGLETON.sum(0,
        Z.valueOf(n).subtract(1).longValueExact(), k -> Functions.PARTITIONS.z(k)))
        .subtract(Functions.PARTITIONS.z(Z.valueOf(n).subtract(1)).multiply(Integers.SINGLETON.sum(0,
        Z.valueOf(n).subtract(1).subtract(1).longValueExact(), k -> Functions.PARTITIONS.z(k)))));
  }
}
