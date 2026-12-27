package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A247151 Numbers n such that abs(36*n^2 - 810*n + 2753) is prime.
 * @author Gregory Morse
 */
public class A247151 extends FilterSequence {

  /** Construct the sequence. */
  public A247151() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.square().multiply(36).subtract(n.multiply(810)).add(2753).abs().isProbablePrime());
  }
}
