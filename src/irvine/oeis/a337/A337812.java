package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A337812 Numbers k such that the number of prime factors, counted with multiplicity, of 2^k - 1 is greater than the corresponding count for 2^k + 1.
 * @author Gregory Morse
 */
public class A337812 extends FilterSequence {

  /** Construct the sequence. */
  public A337812() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(Z.valueOf(2).pow(n).subtract(1)).compareTo(Functions.BIG_OMEGA.z(Z.valueOf(2)
        .pow(n).add(1))) > 0);
  }
}
