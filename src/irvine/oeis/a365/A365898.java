package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A365898 Expansion of e.g.f. exp( Sum_{k&gt;=0} x^(4*k+5) / (4*k+5)! ).
 * @author Georg Fischer
 */
public class A365898 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A365898() {
    super(new LambdaSequence(1, n -> n > 1 && n % 4 == 1 ? Z.ONE : Z.ZERO));
  }
}
