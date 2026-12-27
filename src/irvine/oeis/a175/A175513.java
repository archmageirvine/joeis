package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175513 Numbers k for which 6k+1, 24k+5, 432k^2+72k-1, and 432k^2+90k-1 are all prime.
 * @author Gregory Morse
 */
public class A175513 extends FilterSequence {

  /** Construct the sequence. */
  public A175513() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(6).add(1).isProbablePrime() && n.multiply(24).add(5).isProbablePrime() && n.square()
        .multiply(432).add(n.multiply(72)).subtract(1).isProbablePrime() && n.square().multiply(432).add(n
        .multiply(90)).subtract(1).isProbablePrime());
  }
}
