package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A094739 Numbers m such that 4^k*m, for integer k &gt;= 0, are numbers having a unique partition into three squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A094739 extends FiniteSequence {

  /** Construct the sequence. */
  public A094739() {
    super(1, FINITE, new int[0]);
    final A094942 unique = new A094942();
    // Take the 33 known representatives not divisible by 4.
    while (size() < 33) {
      final Z n = unique.next();
      if (n.mod(4) != 0) {
        add(n);
      }
    }
  }
}
