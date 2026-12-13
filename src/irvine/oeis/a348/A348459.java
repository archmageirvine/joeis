package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a307.A307720;

/**
 * A348459 a(n) = max(A307720(n), A307720(n+1)).
 * @author Gregory Morse
 */
public class A348459 extends Combiner {

  /** Construct the sequence. */
  public A348459() {
    super(1, new A307720(), new A307720().skip(1), Z::max);
  }
}
