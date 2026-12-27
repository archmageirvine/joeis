package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A188539 Numbers n such that n^2 plus number of divisors of n^2 is prime.
 * @author Gregory Morse
 */
public class A188539 extends FilterSequence {

  /** Construct the sequence. */
  public A188539() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(Functions.SIGMA.z(0, n.square())).isProbablePrime());
  }
}
