package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239993 Numbers n such that n*sigma(n) is not divisible by 6.
 * @author Gregory Morse
 */
public class A239993 extends FilterSequence {

  /** Construct the sequence. */
  public A239993() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.multiply(Functions.SIGMA.z(1, n)).mod(Z.valueOf(6)).equals(Z.valueOf(0)));
  }
}
