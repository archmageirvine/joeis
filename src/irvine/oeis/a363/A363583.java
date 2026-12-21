package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A363583 Numbers k such that 2*phi(k)+k is a prime, where phi is A000010.
 * @author Gregory Morse
 */
public class A363583 extends FilterSequence {

  /** Construct the sequence. */
  public A363583() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).multiply(2).add(n).isProbablePrime());
  }
}
