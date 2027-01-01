package irvine.oeis.a279;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A279814 Numbers n such that the average of the squares of the proper divisors of n is an integer.
 * @author Gregory Morse
 */
public class A279814 extends FilterSequence {

  /** Construct the sequence. */
  public A279814() {
    super(1, new A000027(), n -> !n.equals(Z.ONE) && Jaguar.factor(n).sigma(2).subtract(n.square()).mod(Functions.SIGMA0.z(n).subtract(1)).isZero());
  }
}
