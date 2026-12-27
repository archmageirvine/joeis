package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A164042 Primes p such that 2*p^2+4*p+1 is also prime.
 * @author Gregory Morse
 */
public class A164042 extends FilterSequence {

  /** Construct the sequence. */
  public A164042() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && n.square().multiply(2).add(n.multiply(4)).add(1).isProbablePrime());
  }
}
