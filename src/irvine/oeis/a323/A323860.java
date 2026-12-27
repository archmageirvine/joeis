package irvine.oeis.a323;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A323860 Table read by antidiagonals where A(n,k) is the number of n X k aperiodic binary arrays.
 * @author Gregory Morse
 */
public class A323860 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A323860() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return A323861.aperiodic(n, k).multiply((long) n * k);
      }
    });
  }
}
