package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A289363 Primes p such that p^2 + p - 1 is composite.
 * @author Gregory Morse
 */
public class A289363 extends FilterSequence {

  /** Construct the sequence. */
  public A289363() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> n.isProbablePrime() && (!n.square().add(n).subtract(1).isProbablePrime()));
  }
}
