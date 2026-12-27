package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A321869 Numbers k such that m = 3k^2 + 2k + 10 and 3m - 2 are both primes.
 * @author Gregory Morse
 */
public class A321869 extends FilterSequence {

  /** Construct the sequence. */
  public A321869() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().multiply(3).add(n.multiply(2)).add(10).isProbablePrime() && n.square().multiply(9).add(n
        .multiply(6)).add(28).isProbablePrime());
  }
}
