package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A177150 Numbers k such that k^2 + prime(k)^2 is a prime.
 * @author Gregory Morse
 */
public class A177150 extends FilterSequence {

  /** Construct the sequence. */
  public A177150() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(Functions.PRIME.z(n).square()).isProbablePrime());
  }
}
