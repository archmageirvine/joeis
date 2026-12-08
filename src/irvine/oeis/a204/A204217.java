package irvine.oeis.a204;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a323.A323345;

/**
 * A204217 G.f.: Sum_{n&gt;=1} n * x^(n*(n+1)/2) / (1 - x^n).
 * @author Gregory Morse
 */
public class A204217 extends LambdaSequence {

  /** Construct the sequence. */
  public A204217() {
    super(1, n -> Z.valueOf(A323345.count(n, 1, true)));
  }
}
