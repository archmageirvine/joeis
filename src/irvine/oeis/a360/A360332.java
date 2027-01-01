package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A360332 Numbers k such that A360331(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A360332 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A360332() {
    super(1, 1, new A360331(), (k, v) -> v.compareTo(Z.valueOf(2L * k)) > 0);
  }
}
