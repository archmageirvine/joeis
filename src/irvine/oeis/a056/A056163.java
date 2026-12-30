package irvine.oeis.a056;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a037.A037843;

/**
 * A056163 Number of ordered antichains on an unlabeled n-set; labeled T_1-hypergraphs with n hyperedges.
 * @author Gregory Morse
 */
public class A056163 extends Sequence0 {

  private final A037843 mOrdered = new A037843();
  private final List<Z> mTerms = new ArrayList<>();
  private final boolean mSigned;

  protected A056163(final boolean signed) {
    mSigned = signed;
  }

  /** Construct the sequence. */
  public A056163() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    mTerms.add(mOrdered.next());
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      final Z t = Functions.STIRLING1.z(n, k).abs().multiply(mTerms.get(k));
      sum = sum.signedAdd(!mSigned || ((n - k) & 1) == 0, t);
    }
    return sum.divide(Functions.FACTORIAL.z(n));
  }
}
