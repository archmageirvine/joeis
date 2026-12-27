package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A272437 Nonnegative numbers n such that abs(-66n^3 + 3845n^2 - 60897n + 251831) is prime.
 * @author Gregory Morse
 */
public class A272437 extends FilterSequence {

  /** Construct the sequence. */
  public A272437() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.pow(3).multiply(-66).add(n.square().multiply(3845)).subtract(n.multiply(60897))
        .add(251831).abs().isProbablePrime());
  }
}
