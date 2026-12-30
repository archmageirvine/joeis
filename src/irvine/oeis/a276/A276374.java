package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a238.A238862;

/**
 * A276374 Numbers n such that A240024(n) = A002808(n).
 * @author Gregory Morse
 */
public class A276374 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A276374() {
    super(1, 1, new A238862(), (n, t) -> t.equals(Z.valueOf(n + 1L)));
  }
}
