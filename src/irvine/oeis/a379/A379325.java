package irvine.oeis.a379;

import irvine.oeis.a005.A005153;
import irvine.oeis.a378.A378202;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379325 Largest primitive practical number p that divides the n-th practical number - A005153(n) such that the radical of the quotient A005153(n)/p is a divisor of p.
 * @author Gregory Morse
 */
public class A379325 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379325() {
    super(1, new A005153(), k -> A378202.largestPrimitiveDivisor(k, true));
  }
}
