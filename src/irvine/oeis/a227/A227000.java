package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227000 Numbers k such that (k+1)^2-k^2 and (k+1)^3-k^3 are both prime.
 * @author Gregory Morse
 */
public class A227000 extends FilterSequence {

  /** Construct the sequence. */
  public A227000() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.add(1).square().subtract(n.square()).isProbablePrime() && n.add(1).pow(3).subtract(n
        .pow(3)).isProbablePrime());
  }
}
