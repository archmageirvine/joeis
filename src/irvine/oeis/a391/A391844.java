package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a053.A053669;

/**
 * A391844 a(n) = 1 if the least prime not dividing the arithmetic derivative of n is equal to the least prime dividing n, otherwise 0. a(1) = 1 by convention.
 * @author Gregory Morse
 */
public class A391844 extends LambdaSequence {

  private static final A053669 LEAST_MISSING_PRIME = new A053669();

  /** Construct the sequence. */
  public A391844() {
    super(1, n -> n == 1 || LEAST_MISSING_PRIME.a(Functions.ARD.z(n)).equals(Functions.LPF.z(n)) ? Z.ONE : Z.ZERO);
  }
}
