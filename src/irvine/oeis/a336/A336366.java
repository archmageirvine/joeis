package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A336366 Numbers k such that gcd(k, prime(k) + prime(k+1)) = 1.
 * @author Gregory Morse
 */
public class A336366 extends FilterSequence {

  /** Construct the sequence. */
  public A336366() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(n, Functions.PRIME.z(n).add(Functions.PRIME.z(n.add(1)))).equals(Z.valueOf(1)));
  }
}
