package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A134003 Positive integers k for which k^2 + (k+5)^2 is prime.
 * @author Gregory Morse
 */
public class A134003 extends FilterSequence {

  /** Construct the sequence. */
  public A134003() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(n.add(5).square()).isProbablePrime());
  }
}
