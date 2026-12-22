package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A141115 Those positive integers k where both d(d(k)) is not coprime to k and d(d(k)) does not divide k, where d(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A141115 extends FilterSequence {

  /** Construct the sequence. */
  public A141115() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.GCD.z(Functions.SIGMA.z(0, Functions.SIGMA.z(0, n)), n)
        .compareTo(Z.valueOf(1)) > 0) && (n.mod(Functions.SIGMA.z(0, Functions.SIGMA.z(0, n)))
        .compareTo(Z.valueOf(0)) > 0));
  }
}
