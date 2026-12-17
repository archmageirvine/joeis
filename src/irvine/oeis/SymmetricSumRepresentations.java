package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Representations with unordered pairs or triples of like summands.
 * Average the fixed counts over permutations within each group. A cycle
 * of length j forces j identical indices, multiplying their term by j.
 * @author Gregory Morse
 */
public class SymmetricSumRepresentations extends AbstractSequence {

  private final List<Sequence> mCounts = new ArrayList<>();
  private final List<Integer> mWeights = new ArrayList<>();
  private int mOrder;

  @SafeVarargs
  private final void add(final int weight, final Function<Z, Z>[] rest, final Function<Z, Z>... terms) {
    final Function<Z, Z>[] all = Arrays.copyOf(rest, rest.length + terms.length);
    System.arraycopy(terms, 0, all, rest.length, terms.length);
    mCounts.add(new SumRepresentationSequence(getOffset(), all));
    mWeights.add(weight);
    mOrder += weight;
  }

  /**
   * Construct the sequence with one unordered group.
   * @param offset first index
   * @param size group size
   * @param f repeated term
   * @param rest remaining independent terms
   */
  @SafeVarargs
  public SymmetricSumRepresentations(final int offset, final int size, final Function<Z, Z> f, final Function<Z, Z>... rest) {
    super(offset);
    if (size == 2) {
      add(1, rest, f, f);
      add(1, rest, k -> f.apply(k).multiply2());
    } else if (size == 3) {
      add(1, rest, f, f, f);
      add(3, rest, f, k -> f.apply(k).multiply2());
      add(2, rest, k -> f.apply(k).multiply(3));
    } else {
      throw new IllegalArgumentException();
    }
  }

  /**
   * Construct the sequence with two unordered pairs.
   * @param offset first index
   * @param f first repeated term
   * @param g second repeated term
   * @param rest remaining independent terms
   */
  @SafeVarargs
  public SymmetricSumRepresentations(final int offset, final Function<Z, Z> f, final Function<Z, Z> g, final Function<Z, Z>... rest) {
    super(offset);
    final Function<Z, Z> twiceF = k -> f.apply(k).multiply2();
    final Function<Z, Z> twiceG = k -> g.apply(k).multiply2();
    add(1, rest, f, f, g, g);
    add(1, rest, twiceF, g, g);
    add(1, rest, f, f, twiceG);
    add(1, rest, twiceF, twiceG);
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (int k = 0; k < mCounts.size(); ++k) {
      sum = sum.add(mCounts.get(k).next().multiply(mWeights.get(k)));
    }
    return sum.divide(mOrder);
  }
}
