package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.Sequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163536 The relative direction (0=straight ahead, 1=turn right, 2=turn left) of the Peano curve A163334 at point n.
 * @author Gregory Morse
 */
public class A163536 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163536() {
    this(new A163534());
  }

  /**
   * Convert absolute directions into relative turns.
   * @param directions stream of directions numbered clockwise
   */
  protected A163536(final Sequence directions) {
    super(new DifferenceSequence(1, directions), v -> {
      final int turn = Math.floorMod(v.intValueExact(), 4);
      return Z.valueOf(turn == 3 ? 2 : turn);
    });
  }
}
