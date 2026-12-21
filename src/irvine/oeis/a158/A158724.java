package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A158724 Numbers n such that prime(n)^2 + 1 is a semiprime.
 * @author Gregory Morse
 */
public class A158724 extends FilterSequence {

  /** Construct the sequence. */
  public A158724() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(Functions.PRIME.z(n).pow(2).add(1)).equals(Z.valueOf(2)));
  }
}
