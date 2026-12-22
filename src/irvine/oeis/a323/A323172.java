package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.a008.A008472;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323172 Denominator of the average of distinct prime factors of n (A008472(n)/A001221(n)).
 * @author Gregory Morse
 */
public class A323172 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A323172() {
    super(2, new A008472().skip(1), (n, v) -> new Q(v, Functions.OMEGA.z(n)).den());
  }
}
