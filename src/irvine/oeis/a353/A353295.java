package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.a000.A000330;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353295 Square nearest to the sum of the first n positive squares.
 * @author Gregory Morse
 */
public class A353295 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353295() {
    this(0, false);
  }

  /**
   * Choose the nearest square or its distance.
   * @param offset first sequence index
   * @param distance whether to return the distance
   */
  protected A353295(final int offset, final boolean distance) {
    super(offset, new A000330().skip(offset), n -> {
      final Z r = n.sqrt();
      final Z below = n.subtract(r.square());
      final Z above = r.multiply2().add(1).subtract(below);
      if (distance) {
        return below.min(above);
      }
      return below.compareTo(above) < 0 ? n.subtract(below) : n.add(above);
    });
  }
}
