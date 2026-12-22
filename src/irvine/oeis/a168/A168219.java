package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A168219 Naturals n for which 1 + 10*n^3 (A168147) is prime.
 * @author Gregory Morse
 */
public class A168219 extends FilterSequence {

  /** Construct the sequence. */
  public A168219() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.pow(3).multiply(10).add(1).isProbablePrime());
  }
}
