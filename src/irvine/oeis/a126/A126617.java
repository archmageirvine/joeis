package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A126617 a(n) = Sum_{i=0..n} (-2)^(n-i)*B(i)*binomial(n,i) where B(n) = Bell numbers A000110(n).
 * @author Georg Fischer
 */
public class A126617 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A126617() {
    super(new LambdaSequence(1, n -> n == 1 ? Z.NEG_ONE : Z.ONE));
  }
}
