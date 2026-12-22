package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A349748 Primes p for which 2^p-1 and 5^p-1 are not relatively prime.
 * @author Gregory Morse
 */
public class A349748 extends FilterSequence {

  /** Construct the sequence. */
  public A349748() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.isProbablePrime() && (Functions.GCD.z(Z.valueOf(2).pow(n).subtract(1), Z.valueOf(5).pow(n)
        .subtract(1)).compareTo(Z.valueOf(1)) > 0));
  }
}
