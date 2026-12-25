package irvine.oeis.a223;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.transform.UnimodalAntidiagonals;
import irvine.oeis.triangle.AntidiagonalSequence;
import irvine.oeis.triangle.DirectArray;

/**
 * A223576 T(n,k)=Number of nXk 0..2 arrays with antidiagonals unimodal.
 * @author Gregory Morse
 */
public class A223576 extends AntidiagonalSequence implements DirectArray {

  /** Construct the sequence. */
  public A223576() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return UnimodalAntidiagonals.count(n, k, 2);
      }
    });
  }

  @Override
  public Z a(final long n, final long k) {
    return UnimodalAntidiagonals.count(n, k, 2);
  }
}
