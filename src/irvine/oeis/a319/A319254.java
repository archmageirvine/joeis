package irvine.oeis.a319;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A319254 Array read by antidiagonals: T(n,k) is the number of series-reduced rooted trees with n leaves of k colors.
 * @author Gregory Morse
 */
public class A319254 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A319254() {
    super(1, new MemoryFunctionInt2<>() {
      private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.ROOTED);

      @Override
      protected Z compute(final int n, final int k) {
        return mCounter.any(n, k);
      }
    });
  }
}
