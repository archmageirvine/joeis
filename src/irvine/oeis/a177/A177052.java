package irvine.oeis.a177;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A177052 Ceiling(n/2)-abundant numbers.
 * @author Gregory Morse
 */
public class A177052 extends FilterSequence {

  /** Construct the sequence. */
  public A177052() {
    super(1, new A000027(), n -> java.util.Arrays.stream(Jaguar.factor(n).divisors()).map(d -> d.add(1).divide(2)).reduce(Z.ZERO, Z::add).compareTo(n.add(1).divide(2).multiply2()) > 0);
  }
}
