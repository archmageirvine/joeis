package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115403 Numbers k such that k^3+1 is 3-almost prime (product of three primes).
 * @author Gregory Morse
 */
public class A115403 extends FilterSequence {

  /** Construct the sequence. */
  public A115403() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.pow(3).add(1)).equals(Z.valueOf(3)));
  }
}
