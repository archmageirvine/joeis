package irvine.oeis.a205;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A205524 Numbers n such that gcd(n, sigma(n)) is not equal to sigma(n) mod n.
 * @author Gregory Morse
 */
public class A205524 extends FilterSequence {

  /** Construct the sequence. */
  public A205524() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(n, Functions.SIGMA.z(1, n)).subtract(Functions.SIGMA.z(1, n)).mod(n)
        .compareTo(Z.valueOf(0)) > 0);
  }
}
