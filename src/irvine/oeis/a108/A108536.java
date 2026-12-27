package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A108536 Maximal "digit" in position n from right of numbers in "base American money" representation (A080897).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A108536 extends FiniteSequence {

  /** Construct the sequence. */
  public A108536() {
    super(0, FINITE, new Z[0]);
    int unit = 1;
    for (final int next : new int[] {5, 10, 25, 50, 100, 200, 500, 1000, 2000, 5000, 10000, 50000, 100000, 500000, 1000000, 10000000}) {
      add(Z.valueOf((next - 1) / unit));
      unit = next;
    }
  }
}
