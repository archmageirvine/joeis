package irvine.oeis.a270;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A270420 Numbers n for which A270418(n) &gt; A270419(n).
 * @author Gregory Morse
 */
public class A270420 extends FilterPositionSequence {

  protected A270420(final int sign) {
    super(1, 1, new PairTransformSequence(1, new A270418(), new A270419(), (n, u, v) -> u.subtract(v)), t -> t.signum() == sign);
  }

  /** Construct the sequence. */
  public A270420() {
    this(1);
  }
}
