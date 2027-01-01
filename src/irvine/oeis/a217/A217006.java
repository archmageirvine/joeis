package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A217006 Numbers k such that phi(k-6) = phi(k) = phi(k+6).
 * @author Gregory Morse
 */
public class A217006 extends FilterSequence {

  /** Construct the sequence. */
  public A217006() {
    super(1, new A000027().skip(6), k -> {
      final Z phi = Functions.PHI.z(k);
      return phi.equals(Functions.PHI.z(k.subtract(6))) && phi.equals(Functions.PHI.z(k.add(6)));
    });
  }
}
