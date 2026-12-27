package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a006.A006128;
import irvine.oeis.a089.A089251;

/**
 * A209313 Total number of parts k in all partitions of n such that k does not divide n.
 * @author Gregory Morse
 */
public class A209313 extends A006128 {

  private final Sequence mDividing = new A089251();

  /** Construct the sequence. */
  public A209313() {
    super(1);
    super.next(); // The empty partition has size zero.
  }

  @Override
  public Z next() {
    return super.next().subtract(mDividing.next());
  }
}
