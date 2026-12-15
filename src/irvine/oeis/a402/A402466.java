package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402466 Number of acyclic digraphs (or DAGs) on n labeled nodes in which every node has in-degree at most 3 and there is exactly one source and exactly one sink.
 * @author Gregory Morse
 */
public class A402466 extends Sequence1 {

  private final List<Z> mSingleSource = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mSingleSource.size() + 1;
    // Mark t sinks. For n > 1 a unique source cannot be isolated, so
    // each marked sink must have a nonempty set of at most three parents.
    Z one = n == 1 ? Z.ONE : Z.ZERO;
    Z both = one;
    for (int t = 1; t < n; ++t) {
      final int m = n - t;
      final Z choices = Z.valueOf(m).pow(3).add(5L * m).divide(6);
      final Z term = Binomial.binomial(n, t).multiply(choices.pow(t)).multiply(mSingleSource.get(m - 1));
      one = one.signedAdd((t & 1) != 0, term);
      both = both.signedAdd((t & 1) != 0, term.multiply(t));
    }
    mSingleSource.add(one);
    return both;
  }
}
