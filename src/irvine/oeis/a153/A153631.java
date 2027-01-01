package irvine.oeis.a153;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A153631 Numbers k such that k modulo (product of digits of k) = (sum of digits of k).
 * @author Gregory Morse
 */
public class A153631 extends FilterSequence {

  /** Construct the sequence. */
  public A153631() {
    super(1, new A000027(), n -> {
      final Z p = Functions.DIGIT_PRODUCT.z(n);
      return !p.isZero() && n.mod(p).equals(Functions.DIGIT_SUM.z(n));
    });
  }
}
