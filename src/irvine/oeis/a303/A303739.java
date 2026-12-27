package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A303739 Numbers k such that 9*k^2 + 3*k + 1 (A082040) is prime.
 * @author Gregory Morse
 */
public class A303739 extends FilterSequence {

  /** Construct the sequence. */
  public A303739() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> n.square().multiply(9).add(n.multiply(3)).add(1).isProbablePrime());
  }
}
