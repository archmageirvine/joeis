package irvine.oeis.a190;

import irvine.math.z.Z;
import irvine.oeis.a002.A002024;
import irvine.oeis.a004.A004736;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A190620 Odd numbers with a single zero in their binary expansion.
 * @author Gregory Morse
 */
public class A190620 extends PairTransformSequence {

  /** Construct the sequence. */
  public A190620() {
    super(1, new A002024(), new A004736(), (n, u, v) -> Z.ONE.shiftLeft(u.intValueExact() + 2)
            .subtract(1).clearBit(v.intValueExact()));
  }
}
