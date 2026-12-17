package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A014968 Expansion of (1/theta_4 - 1)/2.
 * @author Sean A. Irvine
 */
public class A014968 extends EtaProductSequence {

  /** Construct the sequence. */
  public A014968() {
    super(0, "[1,-2;2,1]");
  }

  @Override
  public Z next() {
    return super.next().divide2();
  }
}
