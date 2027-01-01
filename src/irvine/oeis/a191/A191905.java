package irvine.oeis.a191;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a125.A125493;

/**
 * A191905 Composite deficient numbers k such that (product of proper divisors of k) mod (sum of proper divisors of k) is a prime number.
 * @author Gregory Morse
 */
public class A191905 extends FilterSequence {

  /** Construct the sequence. */
  public A191905() {
    super(1, new A125493(), n -> java.util.Arrays.stream(Jaguar.factor(n).divisors()).reduce(Z.ONE, Z::multiply).divide(n).mod(Functions.SIGMA1.z(n).subtract(n)).isProbablePrime());
  }
}
