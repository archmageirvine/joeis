package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A216836 Numbers n such that sum of decimal digits of n divides phi(n).
 * @author Gregory Morse
 */
public class A216836 extends FilterSequence {

  /** Construct the sequence. */
  public A216836() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).mod(Functions.DIGIT_SUM.z(10, n)).equals(Z.valueOf(0)));
  }
}
