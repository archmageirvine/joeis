package irvine.oeis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import irvine.util.Permutation;

/**
 * Lists integers that satisfy a predicate of their unordered prime exponents.
 * @author Gregory Morse
 */
public class PrimeSignatureFilterSequence extends Sequence1 {

  private static final class State {
    private final Z mValue;
    private final int[] mIndices;
    private final int[] mExponents;

    private State(final Z value, final int[] indices, final int[] exponents) {
      mValue = value;
      mIndices = indices;
      mExponents = exponents;
    }
  }

  private final Predicate<int[]> mKeep;
  private final Sequence mMinima = new A025487();
  private final PriorityQueue<State> mQueue = new PriorityQueue<>(Comparator.comparing(s -> s.mValue));
  private Z mLower = mMinima.next();

  /**
   * Select numbers by their signatures.
   * @param keep predicate invariant under permutations of prime exponents
   */
  public PrimeSignatureFilterSequence(final Predicate<int[]> keep) {
    mKeep = keep;
  }

  private void openSignature() {
    final FactorSequence fs = Jaguar.factor(mLower);
    final int[] exponents = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray();
    if (mKeep.test(exponents)) {
      final Permutation orders = new Permutation(exponents);
      int[] e;
      while ((e = orders.next()) != null) {
        final int[] indices = new int[e.length];
        Z value = Z.ONE;
        for (int k = 0; k < e.length; ++k) {
          indices[k] = k + 1;
          value = value.multiply(Functions.PRIME.z(indices[k]).pow(e[k]));
        }
        mQueue.add(new State(value, indices, e.clone()));
      }
    }
    mLower = mMinima.next();
  }

  @Override
  public Z next() {
    // Every unseen signature has minimum at least mLower.
    while (mQueue.isEmpty() || mLower.compareTo(mQueue.peek().mValue) <= 0) {
      openSignature();
    }
    final State s = mQueue.remove();
    final int[] indices = s.mIndices;
    // A nonminimal tuple has a unique parent, obtained by decreasing the
    // first index that exceeds its minimum. Only its inverse moves are used.
    for (int k = 0; k < indices.length; ++k) {
      final int j = indices[k];
      if (k + 1 == indices.length || j + 1 < indices[k + 1]) {
        final int[] next = indices.clone();
        next[k] = j + 1;
        final int e = s.mExponents[k];
        final Z value = s.mValue.divide(Functions.PRIME.z(j).pow(e)).multiply(Functions.PRIME.z(j + 1L).pow(e));
        mQueue.add(new State(value, next, s.mExponents));
      }
      if (j != k + 1) {
        break;
      }
    }
    return s.mValue;
  }
}
