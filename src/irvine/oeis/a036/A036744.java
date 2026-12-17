package irvine.oeis.a036;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a071.A071519;

/**
 * A036744 Penholodigital squares: squares containing each of the digits 1..9 exactly once.
 * @author Georg Fischer
 */
public class A036744 extends FiniteSequence {

  /** Construct the sequence. */
  public A036744() {
    super(1, FINITE, new Z[0]);
    final A071519 seq = new A071519();
    for (Z n; (n = seq.next()) != null; ) {
      add(n.square());
    }
  }
}
