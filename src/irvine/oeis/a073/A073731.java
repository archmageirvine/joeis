package irvine.oeis.a073;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A073731 Least k such that A073729(k) = n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A073731 extends FiniteSequence {

  /** Construct the sequence. */
  public A073731() {
    super(10, FINITE, new Z[0]);
    for (int n = 10; n < 100; ++n) {
      add(Z.valueOf(n % 11 == 0 ? n / 11 : n));
    }
  }
}
