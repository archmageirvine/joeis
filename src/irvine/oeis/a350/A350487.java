package irvine.oeis.a350;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350487 Triangle read by rows: T(n,k) is the number of acyclic digraphs on n labeled nodes with k arcs and a global source, n &gt;= 1, k = 0..n*(n-1)/2.
 * @author Gregory Morse
 */
public class A350487 extends Sequence1 {
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> C = Polynomial.create(1, 1);
  private final List<Polynomial<Z>> mSources = new ArrayList<>();
  private final boolean mSingleSink;
  private Polynomial<Z> mRow = RING.one();
  private int mM = -1;

  /**
   * Construct the sequence.
   * @param singleSink also require a unique sink
   */
  protected A350487(final boolean singleSink) {
    mSingleSink = singleSink;
    mSources.add(RING.zero());
    mSources.add(RING.one());
  }

  /** Construct the sequence. */
  public A350487() {
    this(false);
  }

  private Polynomial<Z> nextRow() {
    final int n = mSources.size();
    Polynomial<Z> sum = RING.zero();
    Polynomial<Z> unique = RING.zero();
    for (int k = 1; k < n; ++k) {
      final Polynomial<Z> links = RING.subtract(RING.pow(C, n - k), RING.one());
      final Polynomial<Z> term = RING.multiply(RING.multiply(mSources.get(n - k), RING.pow(links, k)), Binomial.binomial(n, k));
      sum = RING.signedAdd((k & 1) == 1, sum, term);
      if (mSingleSink) {
        // Mark one of the k selected sinks in the inclusion-exclusion sum.
        unique = RING.signedAdd((k & 1) == 1, unique, RING.multiply(term, Z.valueOf(k)));
      }
    }
    mSources.add(sum);
    return mSingleSink ? unique : sum;
  }

  @Override
  public Z next() {
    if (++mM > mRow.degree()) {
      mRow = nextRow();
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
