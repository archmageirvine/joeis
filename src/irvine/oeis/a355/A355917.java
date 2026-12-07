package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A355917 Variant of Inventory Sequence A342585 where indices are also counted (short version).
 * @author Gregory Morse
 */
public class A355917 extends AbstractSequence {

  /** Construct the sequence. */
  public A355917() {
    super(1);
  }

  private final Sequence mA = new A355916();
  @Override
  public Z next() {
    final Z count = mA.next();
    mA.next();
    return count;
  }
}
