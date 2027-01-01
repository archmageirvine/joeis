package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a094.A094758;

/**
 * A095300 Numbers k such that A094758(k) &lt; k.
 * @author Gregory Morse
 */
public class A095300 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A095300() {
    super(1, 1, new A094758(), (k, v) -> v.compareTo(Z.valueOf(k)) < 0);
  }
}
