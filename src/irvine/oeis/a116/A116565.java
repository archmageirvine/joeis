package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000384;

/**
 * A116565 Hexagonal numbers whose number of divisors is also a hexagonal number.
 * @author Gregory Morse
 */
public class A116565 extends FilterSequence {

  /** Construct the sequence. */
  public A116565() {
    super(1, new A000384(), n -> {
      if (n.isZero()) {
        return false;
      }
      final Z d = Functions.SIGMA0.z(n).multiply(8).add(1);
      return d.isSquare() && Functions.SQRT.z(d).mod(4) == 3;
    });
  }
}
