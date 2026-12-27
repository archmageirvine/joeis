package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A129389 Numbers k such that the mean of 5 consecutive squares starting with k^2 is prime.
 * @author Gregory Morse
 */
public class A129389 extends FilterSequence {

  /** Construct the sequence. */
  public A129389() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(n.multiply(4)).add(6).isProbablePrime());
  }
}
