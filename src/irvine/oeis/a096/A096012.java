package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096012 Numbers k such that k^2+1 and (k+2)^2+1 are both prime; twin k^2+1 primes.
 * @author Gregory Morse
 */
public class A096012 extends FilterSequence {

  /** Construct the sequence. */
  public A096012() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(1).isProbablePrime() && n.add(2).square().add(1).isProbablePrime());
  }
}
