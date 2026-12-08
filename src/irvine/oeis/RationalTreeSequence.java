package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Numerators or denominators in successive generations of a rational tree.
 * @author Gregory Morse
 */
public class RationalTreeSequence extends Sequence1 {

  private final Function<Q, Z> mComponent;
  private final Comparator<Q> mOrder;
  private final Map<Integer, List<Q>> mFuture = new TreeMap<>();
  private final int mIncrement;
  private final int mReciprocal;
  private final int mAdditionDelay;
  private final int mFractionDelay;
  private final boolean mReverseFraction;
  private final boolean mSigned;
  private final Set<Q> mSeen;
  private int mGeneration = 0;
  private Iterator<Q> mRow;

  /**
   * A breadth-first traversal under x -&gt; x + d and x -&gt; c / x.
   * @param component component to return
   * @param increment d
   * @param reciprocal c
   * @param order order within each row, or null for discovery order
   * @param roots first generation
   */
  protected RationalTreeSequence(final Function<Q, Z> component, final int increment, final int reciprocal, final Comparator<Q> order, final long... roots) {
    mComponent = component;
    mOrder = order;
    mIncrement = increment;
    mReciprocal = reciprocal;
    mAdditionDelay = 1;
    mFractionDelay = 1;
    mReverseFraction = false;
    mSigned = false;
    mSeen = new HashSet<>();
    for (final long r : roots) {
      enqueue(1, new Q(r));
    }
    mRow = List.<Q>of().iterator();
  }

  /**
   * A traversal with weighted edges x -&gt; x + 1 and
   * x -&gt; x / (x + 1) or x -&gt; 1 / (x + 1).
   * @param component component to return
   * @param additionDelay cost of x -&gt; x + 1
   * @param fractionDelay cost of the edge to a fraction
   * @param reverseFraction true for the rule 1 / (x + 1)
   * @param signed whether to include zero and negative reciprocals
   * @param order order within each row
   */
  protected RationalTreeSequence(final Function<Q, Z> component, final int additionDelay, final int fractionDelay,
                                 final boolean reverseFraction, final boolean signed, final Comparator<Q> order) {
    mComponent = component;
    mOrder = order;
    mIncrement = 1;
    mReciprocal = 0;
    mAdditionDelay = additionDelay;
    mFractionDelay = fractionDelay;
    mReverseFraction = reverseFraction;
    mSigned = signed;
    mSeen = null;
    enqueue(1, Q.ONE);
    mRow = (signed ? List.of(Q.ZERO) : List.<Q>of()).iterator();
  }

  private void enqueue(final int generation, final Q x) {
    if (mSeen == null || mSeen.add(x)) {
      mFuture.computeIfAbsent(generation, k -> new ArrayList<>()).add(x);
    }
  }

  private void advance() {
    final List<Q> row = mFuture.remove(++mGeneration);
    for (final Q x : row) {
      final Q y = x.add(mIncrement);
      enqueue(mGeneration + mAdditionDelay, y);
      if (mReciprocal == 0) {
        enqueue(mGeneration + mFractionDelay, mReverseFraction ? y.reciprocal() : x.divide(y));
      } else if (x.signum() != 0) {
        enqueue(mGeneration + 1, new Q(mReciprocal).divide(x));
      }
    }
    if (mSigned) {
      for (int k = row.size() - 1; k >= 0; --k) {
        row.add(row.get(k).reciprocal().negate());
      }
    }
    if (mOrder != null) {
      row.sort(mOrder);
    }
    mRow = row.iterator();
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      advance();
    }
    return mComponent.apply(mRow.next());
  }
}
