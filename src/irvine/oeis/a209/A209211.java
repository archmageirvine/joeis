package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A209211 Numbers k such that k-1 and phi(k) are relatively prime.
 * @author Gregory Morse
 */
public class A209211 extends FilterSequence {

  /** Construct the sequence. */
  public A209211() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.GCD.z(n.subtract(1), Functions.PHI.z(n)).equals(Z.valueOf(1)));
  }
}
