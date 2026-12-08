package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402786 Records in A402487.
 * @author Gregory Morse
 */
public class A402786 extends Sequence1 {

  /** Construct the sequence. */
  public A402786() {
    super();
  }

  private final A402787 mPositions = new A402787();

  @Override
  public Z next() {
    mPositions.next();
    return mPositions.recordValue();
  }
}
