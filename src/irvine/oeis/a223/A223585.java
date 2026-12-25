package irvine.oeis.a223;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.transform.UnimodalAntidiagonals;
import irvine.oeis.triangle.AntidiagonalSequence;
import irvine.oeis.triangle.DirectArray;

/**
 * A223585 T(n,k)=Number of nXk 0..3 arrays with antidiagonals unimodal.
 * @author Gregory Morse
 */
public class A223585 extends AntidiagonalSequence implements DirectArray {

  /** Construct the sequence. */
  public A223585() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return UnimodalAntidiagonals.count(n, k, 3);
      }
    });
  }

  @Override
  public Z a(final long n, final long k) {
    return UnimodalAntidiagonals.count(n, k, 3);
  }
}
