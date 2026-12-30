package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A344759 a(n) = n divided by the smallest divisor d of n for which A011772(d) = A011772(n), where A011772(n) is the smallest number m such that m(m+1)/2 is divisible by n.
 * @author Gregory Morse
 */
public class A344759 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A344759() {
    super(1, (t, n) -> Z.valueOf(n).divide(t), new A344758());
  }
}
