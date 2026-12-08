package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a336.A336957;

/**
 * A338068 Numbers k such that A336957(k) is even and less than k.
 * @author Gregory Morse
 */
public class A338068 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338068() {
    super(1, 1, new A336957(), (n, k) -> k.isEven() && k.compareTo(Z.valueOf(n)) < 0);
  }
}
