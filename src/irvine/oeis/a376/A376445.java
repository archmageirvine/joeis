package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a374.A374941;

/**
 * A376445 Numbers k such that A374941(k) &gt; k.
 * @author Gregory Morse
 */
public class A376445 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376445() {
    super(1, 1, new A374941(), (n, k) -> k.compareTo(Z.valueOf(n)) > 0);
  }
}
