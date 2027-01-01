package irvine.oeis.a177;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A177085 Ceiling(n/3)-abundant numbers.
 * @author Gregory Morse
 */
public class A177085 extends FilterSequence {

  /** Construct the sequence. */
  public A177085() {
    super(1, new A000027(), n -> java.util.Arrays.stream(Jaguar.factor(n).divisors()).map(d -> d.add(2).divide(3)).reduce(Z.ZERO, Z::add).compareTo(n.add(2).divide(3).multiply2()) > 0);
  }
}
