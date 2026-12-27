package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A321871 Numbers k such that m = 4k^2 + 2k + 17 and 4m - 3 are both primes.
 * @author Gregory Morse
 */
public class A321871 extends FilterSequence {

  /** Construct the sequence. */
  public A321871() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().multiply(4).add(n.multiply(2)).add(17).isProbablePrime() && n.square().multiply(16).add(n
        .multiply(8)).add(65).isProbablePrime());
  }
}
