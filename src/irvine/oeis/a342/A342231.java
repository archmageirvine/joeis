package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342231 Total sum of parts which are powers of 2 in all partitions of n.
 * @author Gregory Morse
 */
public class A342231 extends LambdaSequence {

  /** Construct the sequence. */
  public A342231() {
    super(0, n ->
      Integers.SINGLETON.sum(1, n, k -> Z.TWO.pow(Functions.VALUATION.z(Z.TWO.multiply(k), Z.TWO))
        .subtract(1).multiply(Functions.PARTITIONS.z(Z.valueOf(n).subtract(k)))));
  }
}
