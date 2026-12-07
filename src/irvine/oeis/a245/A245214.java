package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A245214 Numbers k such that A245212(k) &lt; 0.
 * @author Gregory Morse
 */
public class A245214 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A245214() {
    super(1, 1, new A245212(), v -> v.compareTo(Z.valueOf(0)) < 0);
  }
}
