package irvine.oeis.a115;

import irvine.math.z.Z;

/**
 * A115806 Sequence A115805 in binary.
 * @author Georg Fischer
 */
public class A115806 extends A115805 {

  /** Construct the sequence. */
  public A115806() {
    setOffset(0);
  }

  @Override
  public Z next() {
    return new Z(super.next().toString(2));
  }
}
