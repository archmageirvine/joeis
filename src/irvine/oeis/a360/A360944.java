package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A360944 Numbers m such that phi(m) is a triangular number, where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A360944 extends FilterSequence {

  /** Construct the sequence. */
  public A360944() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).multiply(8).add(1).isSquare());
  }
}
