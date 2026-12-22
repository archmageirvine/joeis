package irvine.oeis.a205;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A205525 Nonprime numbers k such that gcd(k, sigma(k)) == sigma(k) (mod k).
 * @author Gregory Morse
 */
public class A205525 extends FilterSequence {

  /** Construct the sequence. */
  public A205525() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.isProbablePrime()) && Functions.GCD.z(n, Functions.SIGMA.z(1, n)).subtract(Functions.SIGMA.z(1,
        n)).mod(n).equals(Z.valueOf(0)));
  }
}
