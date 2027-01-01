package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A115918 Numbers k such that sigma(k) - phi(k) is a 4th power.
 * @author Gregory Morse
 */
public class A115918 extends FilterSequence {

  /** Construct the sequence. */
  public A115918() {
    super(1, new A000027(), n -> {
      final Z diff = Functions.SIGMA1.z(n).subtract(Functions.PHI.z(n));
      return diff.isSquare() && diff.sqrt().isSquare();
    });
  }
}
