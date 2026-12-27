package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A094320 Numbers n &gt;= 0 such that Lehmer's polynomial 263*n^2+3 is prime.
 * @author Gregory Morse
 */
public class A094320 extends FilterSequence {

  /** Construct the sequence. */
  public A094320() {
    super(0, new LambdaSequence(0, Z::valueOf), n -> n.square().multiply(263).add(3).isProbablePrime());
  }
}
