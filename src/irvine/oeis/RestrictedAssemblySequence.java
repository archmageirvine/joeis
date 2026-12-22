package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Labelled assemblies with restrictions on multiplicities of components of each size.
 * @author Gregory Morse
 */
public class RestrictedAssemblySequence extends AbstractSequence {

  /** Structure carried by one component. */
  public enum Structure {
    /** Unordered block. */
    SET,
    /** Linearly ordered block. */
    LIST,
    /** Cyclically ordered block. */
    CYCLE
  }

  /** Allowed positive multiplicities. Zero is always allowed. */
  public enum Multiplicity {
    /** All. */
    ANY,
    /** Even. */
    EVEN,
    /** Odd. */
    ODD,
    /** Only one. */
    SINGLE,
    /** None. */
    NONE
  }

  private final int mStride;
  private final Structure mStructure;
  private final Multiplicity mOdd;
  private final Multiplicity mEven;
  private final List<Z[]> mRows = new ArrayList<>();
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param stride ground set size is stride times the index
   * @param structure structure of one component
   * @param odd multiplicities for odd sizes
   * @param even multiplicities for even sizes
   */
  protected RestrictedAssemblySequence(final int offset, final int stride, final Structure structure, final Multiplicity odd, final Multiplicity even) {
    super(offset);
    mN = offset - 1;
    mStride = stride;
    mStructure = structure;
    mOdd = odd;
    mEven = even;
    mRows.add(new Z[] {Z.ONE});
  }

  private Z weight(final int k) {
    switch (mStructure) {
      case CYCLE:
        return Functions.FACTORIAL.z(k - 1);
      case LIST:
        return Functions.FACTORIAL.z(k);
      default:
        return Z.ONE;
    }
  }

  private void appendRow() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    row[0] = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Multiplicity rule = (k & 1) == 0 ? mEven : mOdd;
      Z sum = row[k - 1];
      if (rule != Multiplicity.NONE) {
        final Z w = weight(k);
        Z select = Z.ONE;
        for (int j = 1, rem = n - k; rem >= 0; ++j, rem -= k) {
          // Choose the new block, then divide out the order of the j blocks.
          select = select.multiply(Binomial.binomial(rem + k, k)).multiply(w).divide(j);
          if (rule == Multiplicity.ANY || (j & 1) == (rule == Multiplicity.EVEN ? 0 : 1)) {
            sum = sum.add(select.multiply(mRows.get(rem)[Math.min(rem, k - 1)]));
          }
          if (rule == Multiplicity.SINGLE) {
            break;
          }
        }
      }
      row[k] = sum;
    }
    mRows.add(row);
  }

  @Override
  public Z next() {
    final int n = Math.multiplyExact(mStride, ++mN);
    while (mRows.size() <= n) {
      appendRow();
    }
    return mRows.get(n)[n];
  }
}
