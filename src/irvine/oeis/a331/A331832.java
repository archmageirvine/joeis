package irvine.oeis.a331;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Negabinary;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331832 Numbers k such that all the divisors of k have an odd number of 1's in their negabinary representations.
 * @author Gregory Morse
 */
public class A331832 extends FilterSequence {

  /** Construct the sequence. */
  public A331832() {
    super(new A000027(), n -> Arrays.stream(Jaguar.factor(n).divisors())
      .allMatch(v -> (Negabinary.bits(v).bitCount() & 1) != 0));
  }
}
