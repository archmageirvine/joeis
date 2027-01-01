package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A360525 Numbers k such that A360522(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A360525 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A360525() {
    super(1, 1, new A360522(), (k, v) -> v.compareTo(Z.valueOf(2L * k)) > 0);
  }
}
