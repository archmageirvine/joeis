package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116000 phi(n) + sigma(n) gives a semiprime (A001358).
 * @author Gregory Morse
 */
public class A116000 extends FilterSequence {

  /** Construct the sequence. */
  public A116000() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(Functions.PHI.z(n).add(Functions.SIGMA.z(1, n))).equals(Z.valueOf(2)));
  }
}
