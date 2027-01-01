package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000201;

/**
 * A316262 Numbers k such that gcd(k, floor(phi*k)) &gt; 1, where phi is the golden ratio.
 * @author Gregory Morse
 */
public class A316262 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A316262() {
    super(1, 1, new A000201(), (k, v) -> !v.gcd(Z.valueOf(k)).isOne());
  }
}
