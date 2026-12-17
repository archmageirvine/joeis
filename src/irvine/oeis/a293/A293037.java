package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A293037 E.g.f.: exp(1 + x - exp(x)).
 * @author Georg Fischer
 */
public class A293037 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A293037() {
    super(new LambdaSequence(1, n -> n == 1 ? Z.ZERO : Z.NEG_ONE));
  }
}
