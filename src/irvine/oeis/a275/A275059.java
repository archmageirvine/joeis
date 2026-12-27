package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A275059 Numbers n such that A000010(n) + n^2 is a prime.
 * @author Gregory Morse
 */
public class A275059 extends FilterSequence {

  /** Construct the sequence. */
  public A275059() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(Functions.PHI.z(n)).isProbablePrime());
  }
}
