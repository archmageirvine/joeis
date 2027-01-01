package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A192189 Polynomial-like numbers: numbers whose sequence of number-derivatives (A003415) is monotonically decreasing.
 * @author Gregory Morse
 */
public class A192189 extends FilterSequence {

  /** Construct the sequence. */
  public A192189() {
    super(1, new A000027(), n -> {
      Z k = n;
      while (!k.isZero()) {
        final Z d = Functions.ARD.z(k);
        if (d.compareTo(k) >= 0) {
          return false;
        }
        k = d;
      }
      return true;
    });
  }
}
