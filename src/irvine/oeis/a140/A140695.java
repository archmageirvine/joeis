package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A140695 A number n is included if the number of positive divisors of n is neither a divisor of n nor is coprime to n.
 * @author Gregory Morse
 */
public class A140695 extends FilterSequence {

  /** Construct the sequence. */
  public A140695() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Z.valueOf(1).compareTo(n.mod(Functions.SIGMA0.z(n))) < 0) && (Functions.GCD.z(n,
        Functions.SIGMA0.z(n)).compareTo(Z.valueOf(1)) > 0));
  }
}
