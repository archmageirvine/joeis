package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A095738 Numbers that are coprime to sigma but are not prime powers.
 * @author Gregory Morse
 */
public class A095738 extends FilterSequence {

  /** Construct the sequence. */
  public A095738() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.OMEGA.z(n).compareTo(Z.valueOf(1)) > 0) && Functions.GCD.z(n, Functions.SIGMA.z(1,
        n)).equals(Z.valueOf(1)));
  }
}
