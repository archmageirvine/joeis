package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a326.A326042;

/**
 * A348739 Numbers k for which A326042(k) &gt; k.
 * @author Gregory Morse
 */
public class A348739 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A348739() {
    super(1, 1, new A326042(), (k, v) -> v.compareTo(Z.valueOf(k)) > 0);
  }
}
