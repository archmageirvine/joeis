package irvine.oeis.a323;

import irvine.math.z.Z;

/**
 * A323864 Number of aperiodic binary arrays of size n.
 * @author Gregory Morse
 */
public class A323864 extends A323865 {

  /** Construct the sequence. */
  public A323864() {
    super();
  }

  private long mArea = -1;

  @Override
  public Z next() {
    return super.next().multiply(Math.max(1, ++mArea));
  }
}
