package irvine.oeis.a295;

import irvine.oeis.a003.A003557;
import irvine.oeis.a023.A023900;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A295886 Filter-sequence combining A003557(n) and A023900(n).
 * @author Gregory Morse
 */
public class A295886 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A295886() {
    super(1, new A003557(), new A023900());
  }
}
