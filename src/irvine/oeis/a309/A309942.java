package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A309942 Numbers k such that 2^k - 1 and 2^k + 1 have the same number of prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A309942 extends FilterSequence {

  /** Construct the sequence. */
  public A309942() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(Z.valueOf(2).pow(n).subtract(1)).equals(Functions.BIG_OMEGA.z(Z.valueOf(2)
        .pow(n).add(1))));
  }
}
