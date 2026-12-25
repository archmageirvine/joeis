package irvine.oeis.a223;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.transform.UnimodalAntidiagonals;
import irvine.oeis.triangle.AntidiagonalSequence;
import irvine.oeis.triangle.DirectArray;

/**
 * A223569 T(n,k)=Number of nXk 0..1 arrays with antidiagonals unimodal.
 * @author Gregory Morse
 */
public class A223569 extends AntidiagonalSequence implements DirectArray {

  /** Construct the sequence. */
  public A223569() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return UnimodalAntidiagonals.count(n, k, 1);
      }
    });
  }

  @Override
  public Z a(final long n, final long k) {
    return UnimodalAntidiagonals.count(n, k, 1);
  }
}
