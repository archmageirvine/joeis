package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A172151 Number of partitions of n into two nonsquares.
 * @author Gregory Morse
 */
public class A172151 extends LambdaSequence {

  /** Construct the sequence. */
  public A172151() {
    super(0, n -> Integers.SINGLETON.sum(Functions.SQRT.l(n / 2) + 1, Functions.SQRT.l(n),
      k -> Z.valueOf(n - k * k).isSquare() ? Z.ONE : Z.ZERO).add(n / 2 - Functions.SQRT.l(n)));
  }
}
