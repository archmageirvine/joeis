package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A192459 Coefficient of x in the reduction by x^2-&gt;x+2 of the polynomial p(n,x) defined below in Comments.
 * @author Gregory Morse
 */
public class A192459 extends LambdaSequence {

  /** Construct the sequence. */
  public A192459() {
    super(0, n -> new Q(1, 3).multiply(Z.valueOf(2).pow(Z.valueOf(n).add(1)).multiply(Functions.FACTORIAL.z(Z.valueOf(n).add(1))).add(Functions.MULTIFACTORIAL.z(Z.valueOf(2).multiply(n).subtract(1).longValueExact()))).toZ());
  }
}
