package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a002.A002808;

/**
 * A334880 Numbers k such that gcd(k, k-th composite number) &gt; 1.
 * @author Gregory Morse
 */
public class A334880 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A334880() {
    super(1, 1, new A002808(), (k, v) -> !v.gcd(Z.valueOf(k)).isOne());
  }
}
