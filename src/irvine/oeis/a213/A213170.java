package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A213170 E.g.f.: exp(2*(1-exp(x))).
 * @author Georg Fischer
 */
public class A213170 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A213170() {
    super(new LambdaSequence(1, n -> Z.valueOf(-2)));
  }
}
