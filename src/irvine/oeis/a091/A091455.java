package irvine.oeis.a091;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A091455 Integers n such that 3*phi(n) &lt; n that are not multiples of smaller integers with this property.
 * @author Gregory Morse
 */
public class A091455 extends FilterSequence {

  /** Construct the sequence. */
  public A091455() {
    super(1, new A000027(), n -> {
      if (Functions.PHI.z(n).multiply(3).compareTo(n) >= 0) {
        return false;
      }
      for (final Z p : Jaguar.factor(n).toZArray()) {
        final Z d = n.divide(p);
        if (Functions.PHI.z(d).multiply(3).compareTo(d) < 0) {
          return false;
        }
      }
      return true;
    });
  }
}
