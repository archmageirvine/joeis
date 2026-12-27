package irvine.oeis.a202;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A202980 G.f.: [ Sum_{n&gt;=0} (n+1)*(n+2)*(n+3)/3! * 3^(n*(n-1)) * x^n ]^(1/4).
 * @author Gregory Morse
 */
public class A202980 extends RootSequence {

  /** Construct the sequence. */
  public A202980() {
    super(0, new LambdaSequence(1, n -> Binomial.binomial(n + 3, 3).multiply(Z.THREE.pow((long) n * (n - 1)))), 1, 4);
  }
}
