package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a084.A084688;

/**
 * A260814 Powers of 2 with distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A260814 extends FiniteSequence {

  /** Construct the sequence. */
  public A260814() {
    super(1, FINITE, new Z[0]);
    final A084688 seq = new A084688();
    for (Z k; (k = seq.next()) != null; ) {
      add(Z.ONE.shiftLeft(k.longValueExact()));
    }
  }
}
