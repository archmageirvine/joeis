package irvine.oeis.a131;

import irvine.math.z.ExactQuotient;
import irvine.oeis.a002.A002866;
import irvine.oeis.a036.A036691;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A131206 a(n) = (A002866(n+1) - A036691(n))/192.
 * @author Gregory Morse
 */
public class A131206 extends PairTransformSequence {

  /** Construct the sequence. */
  public A131206() {
    super(0, new A002866().skip(), new A036691(), (n, u, v) -> ExactQuotient.divide(u.subtract(v), 192));
  }
}
