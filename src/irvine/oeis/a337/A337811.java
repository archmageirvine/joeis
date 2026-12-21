package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A337811 Numbers k such that the number of distinct prime factors of 2^k - 1 is less than the corresponding count for 2^k + 1.
 * @author Gregory Morse
 */
public class A337811 extends FilterSequence {

  /** Construct the sequence. */
  public A337811() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(Z.valueOf(2).pow(n).subtract(1)).compareTo(Functions.OMEGA.z(Z.valueOf(2).pow(n)
        .add(1))) < 0);
  }
}
