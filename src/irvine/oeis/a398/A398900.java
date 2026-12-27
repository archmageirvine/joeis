package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a337.A337217;

/**
 * A398900 Prime numbers that can be written as half the sum of three squares in exactly one unique way.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A398900 extends FiniteSequence {

  /** Construct the sequence. */
  public A398900() {
    // The exceptional even prime gives 4 = 0^2 + 0^2 + 2^2.
    super(1, FINITE, Z.TWO);
    final A337217 seq = new A337217();
    Z n;
    while ((n = seq.next()) != null) {
      if (n.isProbablePrime()) {
        add(n);
      }
    }
  }
}
