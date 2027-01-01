package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A256241 Numbers n whose Euler's totient function phi(n), divided by two, plus one, p = (phi(n) / 2) + 1, is a divisor of n.
 * @author Gregory Morse
 */
public class A256241 extends FilterSequence {

  /** Construct the sequence. */
  public A256241() {
    super(1, new A000027(), n -> !n.isOne() && !Z.TWO.equals(n) && n.mod(Functions.PHI.z(n).divide2().add(1)).isZero());
  }
}
