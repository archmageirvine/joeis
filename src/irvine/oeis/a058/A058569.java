package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A058569 McKay-Thompson series of class 22a for Monster.
 * @author Sean A. Irvine
 */
public class A058569 extends AbstractSequence {

  private final EtaProductSequence mA = new EtaProductSequence(0, "[1,-3;2,5;4,-2;11,-3;22,5;44,-2]");
  private final EtaProductSequence mB = new EtaProductSequence(0, "[1,-1;2,-1;4,2;11,-1;22,-1;44,2]");
  private long mN = -1;

  /** Construct the sequence. */
  public A058569() {
    super(-1);
  }

  @Override
  public Z next() {
    final Z a = mA.next();
    return ++mN < 3 ? a : a.add(mB.next().multiply(4));
  }
}
