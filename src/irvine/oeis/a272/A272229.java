package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A272229 Numbers n such that n and 3n+1 have the same number of distinct prime divisors.
 * @author Gregory Morse
 */
public class A272229 extends FilterSequence {

  /** Construct the sequence. */
  public A272229() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.OMEGA.z(n).equals(Functions.OMEGA.z(n.multiply(3).add(1))));
  }
}
