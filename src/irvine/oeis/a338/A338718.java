package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A338718 Define b(1)=1 and for n&gt;1, b(n)=n/b(n-1); then a(n) = floor(b(n)).
 * @author Gregory Morse
 */
public class A338718 extends LambdaSequence {

  /** Construct the sequence. */
  public A338718() {
    super(1, n -> new Q(Functions.MULTIFACTORIAL.z(n), Functions.MULTIFACTORIAL.z(Z.valueOf(n).subtract(1).longValueExact())).floor());
  }
}
