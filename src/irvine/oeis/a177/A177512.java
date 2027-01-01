package irvine.oeis.a177;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A177512 A053735-deficient numbers.
 * @author Gregory Morse
 */
public class A177512 extends FilterSequence {

  /** Construct the sequence. */
  public A177512() {
    super(1, new A000027(), n -> java.util.Arrays.stream(Jaguar.factor(n).divisors()).map(d -> Functions.DIGIT_SUM.z(3, d)).reduce(Z.ZERO, Z::add).compareTo(Functions.DIGIT_SUM.z(3, n).multiply2()) < 0);
  }
}
