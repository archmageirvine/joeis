package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A346739 Expansion of e.g.f.: exp(exp(x) - 4*x - 1).
 * @author Georg Fischer
 */
public class A346739 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A346739() {
    super(new LambdaSequence(1, n -> n == 1 ? Z.valueOf(-3) : Z.ONE));
  }
}
