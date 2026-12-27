package irvine.oeis.a172;

import irvine.oeis.a142.A142458;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A172018 a(n) = A142458(2*n-1, n)/n.
 * @author Gregory Morse
 */
public class A172018 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172018() {
    super(1, new CentralTermSequence(1, new A142458()), (n, v) -> v.divide(n.longValue()));
  }
}
