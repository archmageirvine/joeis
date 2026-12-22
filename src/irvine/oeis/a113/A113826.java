package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A113826 Numbers n such that (n+1)^7 - n^7 is prime.
 * @author Gregory Morse
 */
public class A113826 extends FilterSequence {

  /** Construct the sequence. */
  public A113826() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> n.add(1).pow(7).subtract(n.pow(7)).isProbablePrime());
  }
}
