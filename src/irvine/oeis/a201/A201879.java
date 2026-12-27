package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A201879 Numbers n such that sigma_2(n) - n^2 is a square.
 * @author Gregory Morse
 */
public class A201879 extends FilterSequence {

  /** Construct the sequence. */
  public A201879() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(2, n).subtract(n.square()).isSquare());
  }
}
