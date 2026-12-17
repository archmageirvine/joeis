package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A346738 Expansion of e.g.f.: exp(exp(x) - 3*x - 1).
 * @author Georg Fischer
 */
public class A346738 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A346738() {
    super(new LambdaSequence(1, n -> n == 1 ? Z.valueOf(-2) : Z.ONE));
  }
}
