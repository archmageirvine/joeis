package irvine.oeis.a113;

import irvine.math.lattice.EisensteinSpiralGeometry;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A113653 Isolated semiprimes in the hexagonal spiral.
 * @author Gregory Morse
 */
public class A113653 extends FilterSequence {

  /** Construct the sequence. */
  public A113653() {
    super(new A001358(), n -> {
      for (final long k : EisensteinSpiralGeometry.neighbors(n.longValueExact())) {
        if (k >= 4 && SEMIPRIME.test(Z.valueOf(k))) {
          return false;
        }
      }
      return true;
    });
  }
}
