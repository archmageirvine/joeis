package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a347.A347113;
import irvine.oeis.memory.MemorySequence;

/**
 * A348785 Trajectory of 2 under repeated application of the map x -&gt; A347113(x).
 * @author Gregory Morse
 */
public class A348785 extends AbstractSequence {

  private final MemorySequence mA = MemorySequence.cachedSequence(new A347113());
  private final Z mStart;
  private Z mValue = null;

  /** Construct the sequence. */
  public A348785() {
    this(Z.TWO);
  }

  /**
   * Choose the initial value.
   * @param start starting value of the orbit
   */
  protected A348785(final Z start) {
    super(1);
    mStart = start;
  }

  @Override
  public Z next() {
    mValue = mValue == null ? mStart : mA.a(mValue.intValueExact() - 1L);
    return mValue;
  }
}
