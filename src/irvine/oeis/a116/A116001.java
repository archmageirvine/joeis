package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116001 sigma(n) - phi(n) gives a semiprime (A001358).
 * @author Gregory Morse
 */
public class A116001 extends FilterSequence {

  /** Construct the sequence. */
  public A116001() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(Functions.SIGMA.z(1, n).subtract(Functions.PHI.z(n))).equals(Z.valueOf(2)));
  }
}
