package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A250027 Primes p such that f(p) and f(f(p)) are primes, where f(x) = x^2+3*x+1.
 * @author Gregory Morse
 */
public class A250027 extends FilterSequence {

  /** Construct the sequence. */
  public A250027() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && n.square().add(n.multiply(3)).add(1).isProbablePrime() && n.pow(4).add(n
        .pow(3).multiply(6)).add(n.square().multiply(14)).add(n.multiply(15)).add(5).isProbablePrime());
  }
}
