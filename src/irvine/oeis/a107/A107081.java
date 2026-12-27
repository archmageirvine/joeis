package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A107081 Add 12, 3, 45, 67, 89 (note the difference sequence uses each digit once). Start with 1 for no particular reason; would seem more natural to start with 0.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A107081 extends FiniteSequence {

  /** Construct the sequence. */
  public A107081() {
    super(0, FINITE, Z.ONE);
    int sum = 1;
    for (final int increment : new int[] {12, 3, 45, 67, 89}) {
      sum += increment;
      add(Z.valueOf(sum));
    }
  }
}
