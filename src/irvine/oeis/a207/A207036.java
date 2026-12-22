package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A207036 Numbers k such that the sum of divisors of k is a multiple of 24.
 * @author Gregory Morse
 */
public class A207036 extends FilterSequence {

  /** Construct the sequence. */
  public A207036() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).mod(Z.valueOf(24)).equals(Z.valueOf(0)));
  }
}
