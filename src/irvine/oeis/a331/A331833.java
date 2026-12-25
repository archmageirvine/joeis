package irvine.oeis.a331;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Negabinary;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331833 Numbers k such that all the divisors of k, excluding 1, have an even number of 1's in their negabinary representations.
 * @author Gregory Morse
 */
public class A331833 extends FilterSequence {

  /** Construct the sequence. */
  public A331833() {
    super(new A000027(), n -> Arrays.stream(Jaguar.factor(n).divisors())
      .allMatch(v -> v.equals(Z.ONE) || (Negabinary.bits(v).bitCount() & 1) == 0));
  }
}
