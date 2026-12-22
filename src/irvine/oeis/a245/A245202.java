package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A245202 Numbers k such that tau(k) + phi(k) is a perfect square.
 * @author Gregory Morse
 */
public class A245202 extends FilterSequence {

  /** Construct the sequence. */
  public A245202() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).add(Functions.PHI.z(n)).isSquare());
  }
}
