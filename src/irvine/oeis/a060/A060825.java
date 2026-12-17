package irvine.oeis.a060;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a055.A055521;

/**
 * A060825 Smallest n-digit left truncatable prime of Henry VIII type.
 * @author Georg Fischer, Gregory Morse
 */
public class A060825 extends FiniteSequence {

  /** Construct the sequence. */
  public A060825() {
    super(3, FINITE, new Z[0]);
    final A055521 seq = new A055521();
    int digits = 3;
    for (Z k; (k = seq.next()) != null; ) {
      if (Functions.DIGIT_LENGTH.i(k) == digits) {
        add(k);
        ++digits;
      }
    }
  }
}
