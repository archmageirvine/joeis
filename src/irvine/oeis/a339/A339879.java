package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A339879 Numbers k for which k-1 is a multiple of A053575(k) [the odd part of phi(k)].
 * @author Gregory Morse
 */
public class A339879 extends FilterSequence {

  /** Construct the sequence. */
  public A339879() {
    super(1, new A000027(), n -> {
      final Z phi = Functions.PHI.z(n);
      return n.subtract(1).mod(phi.shiftRight(phi.getLowestSetBit())).isZero();
    });
  }
}
