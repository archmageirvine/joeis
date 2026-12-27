package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a066.A066354;

/**
 * A076121 Complete list of possible cribbage hands.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A076121 extends FiniteSequence {

  /** Construct the sequence. */
  public A076121() {
    super(0, FINITE, new int[0]);
    final A066354 hands = new A066354();
    for (int k = 0; k < hands.size(); ++k) {
      if (!hands.a(k).isZero()) {
        add(Z.valueOf(k));
      }
    }
  }
}
