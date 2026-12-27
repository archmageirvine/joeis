package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A322201 Main diagonal of square table A322200.
 * @author Gregory Morse
 */
public class A322201 extends AbstractSequence {

  private final A322203 mSource = new A322203();
  private boolean mFirst = true;

  /** Construct the sequence. */
  public A322201() {
    super(0);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return mSource.next().multiply2();
  }
}
