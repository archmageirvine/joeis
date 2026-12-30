package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * Apply a composition statistic to the ranks supplied by another sequence.
 * @author Gregory Morse
 */
public class CompositionRankTransform extends SimpleTransformSequence {

  /**
   * Map ranks to functions of their parts in standard composition order.
   * @param offset sequence offset
   * @param seq composition ranks
   * @param map function of the parts
   */
  protected CompositionRankTransform(final int offset, final Sequence seq, final Function<int[], Z> map) {
    super(offset, seq, n -> map.apply(CompositionRankFilter.composition(n)));
  }
}
