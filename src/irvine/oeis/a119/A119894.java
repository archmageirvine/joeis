package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A119894 Numbers k such that 2^k, 3^k, 5^k, 7^k and 11^k have even digit sum.
 * @author Gregory Morse
 */
public class A119894 extends FilterSequence {

  /** Construct the sequence. */
  public A119894() {
    super(1, new A000027(), n -> {
      for (final int base : new int[] {2, 3, 5, 7, 11}) {
        if (Functions.DIGIT_SUM.z(Z.valueOf(base).pow(n.longValueExact())).isOdd()) {
          return false;
        }
      }
      return true;
    });
  }
}
