package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175893 Numbers m such that 2*prime(m)+prime(m+1) is prime.
 * @author Gregory Morse
 */
public class A175893 extends FilterSequence {

  /** Construct the sequence. */
  public A175893() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(2).add(Functions.PRIME.z(n.add(1))).isProbablePrime());
  }
}
