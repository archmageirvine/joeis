package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A002290 Absolute value of Glaisher's alpha(n).
 * @author Sean A. Irvine
 */
public class A002290 extends EtaProductSequence {

  /** Construct the sequence. */
  public A002290() {
    super(0, "[1,-4;2,24;4,-8]");
  }

  @Override
  public Z next() {
    return super.next().abs();
  }
}
