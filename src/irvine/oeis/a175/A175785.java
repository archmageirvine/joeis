package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175785 Numbers n such that the number of distinct prime divisors of n does not divide phi(n).
 * @author Gregory Morse
 */
public class A175785 extends FilterSequence {

  /** Construct the sequence. */
  public A175785() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> !Functions.PHI.z(n).mod(Functions.OMEGA.z(n)).equals(Z.valueOf(0)));
  }
}
