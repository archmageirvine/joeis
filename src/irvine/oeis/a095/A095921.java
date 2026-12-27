package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002182;
import irvine.oeis.a003.A003418;

/**
 * A095921 Intersection of A002182 (highly composite numbers) and A003418 (LCMs of first n positive integers).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095921 extends FiniteSequence {

  /** Construct the sequence. */
  public A095921() {
    super(1, FINITE, new Z[0]);
    final A002182 records = new A002182();
    final A003418 lcm = new A003418();
    Z record = records.next();
    // For n >= 29 one can replace the largest prime in the LCM
    // by a smaller multiplier without decreasing its divisor count.
    for (int n = 0; n <= 28; ++n) {
      final Z t = lcm.next();
      while (record.compareTo(t) < 0) {
        record = records.next();
      }
      if (record.equals(t)) {
        add(t);
        record = records.next();
      }
    }
  }
}
