package irvine.oeis.a209;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.base.BinaryWordOverlapCounts;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A209972 Number of binary words of length n avoiding the subword given by the binary expansion of k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A209972 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A209972() {
    super(new Avoidance());
  }

  private static final class Avoidance extends MemoryFunctionInt2<Z> {
    private final BinaryWordOverlapCounts mCounts = new BinaryWordOverlapCounts(0);

    @Override
    protected Z compute(final int n, final int k) {
      return mCounts.count(n, k, 0);
    }
  }
}
