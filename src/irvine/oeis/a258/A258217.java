package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A258217 Smallest multiple of 7 starting with n, that did not appear earlier.
 * @author Gregory Morse
 */
public class A258217 extends LeastUnusedMultipleSequence {

  private Z mN = Z.ZERO;

  /** Construct the sequence. */
  public A258217() {
    super(0);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    mN = mN.add(1);
    for (Z width = Z.ONE; ; width = width.multiply(10)) {
      final Z start = mN.multiply(width);
      final Z end = start.add(width);
      for (Z t = start.add((7 - start.mod(7)) % 7); t.compareTo(end) < 0; t = t.add(7)) {
        if (!used(t)) {
          return t;
        }
      }
    }
  }
}
