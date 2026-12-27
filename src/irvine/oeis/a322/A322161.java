package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A322161 Numbers k such that m = 8k^2 + 2k + 33 and 8m - 7 are both primes.
 * @author Gregory Morse
 */
public class A322161 extends FilterSequence {

  /** Construct the sequence. */
  public A322161() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().multiply(8).add(n.multiply(2)).add(33).isProbablePrime() && n.square().multiply(64).add(n
        .multiply(16)).add(257).isProbablePrime());
  }
}
