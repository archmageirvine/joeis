package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A268200 Nonnegative numbers k such that abs(k^4 - 97*k^3 + 3294*k^2 - 45458*k + 213589) is prime.
 * @author Gregory Morse
 */
public class A268200 extends FilterSequence {

  /** Construct the sequence. */
  public A268200() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.pow(4).subtract(n.pow(3).multiply(97)).add(n.square().multiply(3294)).subtract(n.multiply(45458))
        .add(213589).abs().isProbablePrime());
  }
}
