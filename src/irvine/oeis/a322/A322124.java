package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A322124 Numbers k such that m = 24*k^2 + 4*k + 73 and 6*m - 5 are both primes.
 * @author Gregory Morse
 */
public class A322124 extends FilterSequence {

  /** Construct the sequence. */
  public A322124() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().multiply(24).add(n.multiply(4)).add(73).isProbablePrime() && n.square().multiply(144).add(n
        .multiply(24)).add(433).isProbablePrime());
  }
}
