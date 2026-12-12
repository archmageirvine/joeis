package irvine.oeis.a111;

import irvine.math.z.ExactQuotient;
import irvine.oeis.a109.A109735;
import irvine.oeis.a109.A109890;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A111241 a(n) = A109735(n)/A109890(n+1).
 * @author Gregory Morse
 */
public class A111241 extends PairTransformSequence {

  /** Construct the sequence. */
  public A111241() {
    super(2, new A109735().skip(), new A109890().skip(2), (n, u, v) -> ExactQuotient.divide(u, v));
  }
}
