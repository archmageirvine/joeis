package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a377.A377091;

/**
 * A380279 Numbers k such that A377091(k) corresponds to a tie.
 * @author Gregory Morse
 */
public class A380279 extends Sequence1 {

  private static final class Ties extends A377091 {
    boolean tied() {
      return isTie();
    }
  }

  private final Ties mA = new Ties();
  private final boolean mIndices;
  private Z mPosition = Z.NEG_ONE;

  /** Construct the sequence. */
  public A380279() {
    this(true);
  }

  /**
   * Choose whether to return positions or the corresponding tie values.
   * @param indices true for positions
   */
  protected A380279(final boolean indices) {
    mIndices = indices;
  }

  @Override
  public Z next() {
    while (true) {
      mPosition = mPosition.add(1);
      final Z value = mA.next();
      if (mA.tied()) {
        return mIndices ? mPosition : value;
      }
    }
  }
}
