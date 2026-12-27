package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A267069 Nonnegative numbers k such that abs(103*k^2 - 4707*k + 50383) is prime.
 * @author Gregory Morse
 */
public class A267069 extends FilterSequence {

  /** Construct the sequence. */
  public A267069() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.square().multiply(103).subtract(n.multiply(4707)).add(50383).abs().isProbablePrime());
  }
}
