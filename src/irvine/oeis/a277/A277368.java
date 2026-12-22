package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A277368 Numbers such that the number of their divisors divide the sum of their aliquot parts.
 * @author Gregory Morse
 */
public class A277368 extends FilterSequence {

  /** Construct the sequence. */
  public A277368() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, n).subtract(n).mod(Functions.SIGMA.z(0, n)).equals(Z.valueOf(0)));
  }
}
