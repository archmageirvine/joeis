package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A177948 Numbers n such that n^2 + reverse of n^2 is a prime.
 * @author Gregory Morse
 */
public class A177948 extends FilterSequence {

  /** Construct the sequence. */
  public A177948() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(Functions.REVERSE.z(10, n.square())).isProbablePrime());
  }
}
