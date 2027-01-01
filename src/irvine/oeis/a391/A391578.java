package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A391578 Numbers k for which A391573(k) &lt; k.
 * @author Gregory Morse
 */
public class A391578 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A391578() {
    super(1, 1, new A391573(), (k, v) -> v.compareTo(Z.valueOf(k)) < 0);
  }
}
