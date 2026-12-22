package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A138666 Numbers n such that every sum of consecutive positive numbers ending in n is not prime.
 * @author Gregory Morse
 */
public class A138666 extends FilterSequence {

  /** Construct the sequence. */
  public A138666() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> (!n.isProbablePrime()) && (!n.multiply(2).subtract(1).isProbablePrime()));
  }
}
