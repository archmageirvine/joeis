package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A131356 Numbers k such that p1 = 10k+9 and p2 = p1+2 are twin primes.
 * @author Gregory Morse
 */
public class A131356 extends FilterSequence {

  /** Construct the sequence. */
  public A131356() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(10).add(9).isProbablePrime() && n.multiply(10).add(11).isProbablePrime());
  }
}
