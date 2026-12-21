package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A238463 Numbers n such that phi(n) * sigma(n) + 1 is a perfect square.
 * @author Gregory Morse
 */
public class A238463 extends FilterSequence {

  /** Construct the sequence. */
  public A238463() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).multiply(Functions.SIGMA.z(1, n)).add(1).isSquare());
  }
}
