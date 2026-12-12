package irvine.oeis.a193;

import irvine.math.z.ExactQuotient;
import irvine.oeis.a220.A220371;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A193365 a(n) = A220371(n)/(4*A220371(n-1)).
 * @author Gregory Morse
 */
public class A193365 extends PairTransformSequence {

  /** Construct the sequence. */
  public A193365() {
    super(1, new A220371(), new A220371().skip(), (n, u, v) -> ExactQuotient.divide(v, u.multiply(4)));
  }
}
