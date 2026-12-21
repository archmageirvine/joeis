package irvine.oeis.a283;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A283599 Numbers k that divide sigma(k^2) - 1.
 * @author Gregory Morse
 */
public class A283599 extends FilterSequence {

  /** Construct the sequence. */
  public A283599() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n.pow(2)).subtract(1).mod(n).equals(Z.valueOf(0)));
  }
}
