package irvine.oeis.a136;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A136377 Write down numbers from 0 to 19 around a circle. Start at 1, jump 7; repeat; when you land on a number it is removed.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A136377 extends FiniteSequence {

  /** Construct the sequence. */
  public A136377() {
    super(0, FINITE, new Z[0]);
    for (final int n : Josephus.permutation(20, k -> k == 1 ? 2 : 7)) {
      add(Z.valueOf(n));
    }
  }
}
