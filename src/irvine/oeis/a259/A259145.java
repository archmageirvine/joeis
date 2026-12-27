package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A259145 Numbers k such that k^2 - phi(k) is prime, where phi() is A000010.
 * @author Gregory Morse
 */
public class A259145 extends FilterSequence {

  /** Construct the sequence. */
  public A259145() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().subtract(Functions.PHI.z(n)).isProbablePrime());
  }
}
