package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Map each composition in standard order to a number.
 * @author Gregory Morse
 */
public class CompositionPartSequence extends AbstractSequence {
  private final Function<int[], Z> mMap;
  private Z mRank;

  /**
   * Choose the first rank and map.
   * @param offset sequence offset
   * @param start rank of the first composition
   * @param map function of the composition parts
   */
  protected CompositionPartSequence(final int offset, final int start, final Function<int[], Z> map) {
    super(offset);
    mRank = Z.valueOf(start - 1L);
    mMap = map;
  }

  @Override
  public Z next() {
    mRank = mRank.add(1);
    return mMap.apply(CompositionRankFilter.composition(mRank));
  }
}
