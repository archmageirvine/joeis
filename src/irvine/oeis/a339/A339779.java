package irvine.oeis.a339;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A339779 Array read by antidiagonals: T(n,k) is the number of homeomorphically irreducible leaf colored trees with n leaves of k colors.
 * @author Gregory Morse
 */
public class A339779 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A339779() {
    super(0, new MemoryFunctionInt2<>() {
      private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.FREE);

      @Override
      protected Z compute(final int n, final int k) {
        return mCounter.any(n, k);
      }
    });
  }
}
