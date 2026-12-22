package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A308268 Numbers k such that 1 + A045763(k) is prime.
 * @author Gregory Morse
 */
public class A308268 extends FilterSequence {

  /** Construct the sequence. */
  public A308268() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.subtract(Functions.PHI.z(n)).subtract(Functions.SIGMA0.z(n)).isProbablePrime());
  }
}
