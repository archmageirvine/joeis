package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A386295 Primes p such that p+1 is a triprime and 2*p+1 is prime.
 * @author Gregory Morse
 */
public class A386295 extends FilterSequence {

  /** Construct the sequence. */
  public A386295() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(3)), n ->
      n.isProbablePrime() && n.multiply(2).add(1).isProbablePrime() && Functions.BIG_OMEGA.z(n
        .add(1)).equals(Z.valueOf(3)));
  }
}
