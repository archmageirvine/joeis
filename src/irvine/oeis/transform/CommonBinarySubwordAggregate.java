package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Aggregate the largest common binary subwords of n and each k from 1 to n.
 * @author Gregory Morse
 */
public class CommonBinarySubwordAggregate extends Sequence1 {

  /** Aggregation to apply. */
  protected enum Kind {
    /** Sum the represented integers. */
    SUM,
    /** Multiply the represented integers. */
    PRODUCT,
    /** Sum earlier terms at indexes given by the represented integers. */
    RECURSIVE_SUM
  }

  private final List<String> mWords = new ArrayList<>();
  private final List<Z> mEarlier = new ArrayList<>(List.of(Z.ZERO));
  private final Kind mKind;

  protected CommonBinarySubwordAggregate(final Kind kind) {
    mKind = kind;
  }

  @Override
  public Z next() {
    if (mKind == Kind.RECURSIVE_SUM && mEarlier.size() == 1) {
      mEarlier.add(Z.ONE);
      return Z.ONE;
    }
    final String word = Integer.toBinaryString(mWords.size() + 1);
    mWords.add(word);
    final List<String> candidates = BinarySubwords.descending(word);
    final List<Z> values = new ArrayList<>();
    for (final String candidate : candidates) {
      final Z value = new Z(candidate, 2);
      values.add(mKind == Kind.RECURSIVE_SUM ? mEarlier.get(value.intValueExact()) : value);
    }
    Z result = mKind == Kind.PRODUCT ? Z.ONE : Z.ZERO;
    for (final String other : mWords) {
      for (int j = 0; j < candidates.size(); ++j) {
        if (other.contains(candidates.get(j))) {
          result = mKind == Kind.PRODUCT ? result.multiply(values.get(j)) : result.add(values.get(j));
          break;
        }
      }
    }
    if (mKind == Kind.RECURSIVE_SUM) {
      mEarlier.add(result);
    }
    return result;
  }
}
