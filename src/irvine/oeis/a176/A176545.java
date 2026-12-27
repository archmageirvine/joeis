package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A176545 Numbers k&gt;0 such that 2*k^2+14*k+5 is prime.
 * @author Gregory Morse
 */
public class A176545 extends FilterSequence {

  /** Construct the sequence. */
  public A176545() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().multiply(2).add(n.multiply(14)).add(5).isProbablePrime());
  }
}
