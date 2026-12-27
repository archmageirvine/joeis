package irvine.oeis.a283;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A283262 Numbers m such that tau(m^2) is a prime.
 * @author Gregory Morse
 */
public class A283262 extends FilterSequence {

  /** Construct the sequence. */
  public A283262() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n.square()).isProbablePrime());
  }
}
