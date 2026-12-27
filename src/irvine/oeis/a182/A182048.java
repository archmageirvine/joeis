package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A182048 Numbers n such that 16n^2-2n-1 and 16n^2+2n-1 are both primes.
 * @author Gregory Morse
 */
public class A182048 extends FilterSequence {

  /** Construct the sequence. */
  public A182048() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().multiply(16).subtract(n.multiply(2)).subtract(1).isProbablePrime() && n.square()
        .multiply(16).add(n.multiply(2)).subtract(1).isProbablePrime());
  }
}
