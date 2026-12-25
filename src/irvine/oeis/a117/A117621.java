package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002033;

/**
 * A117621 Number of double-perfect partitions of n.
 * @author Gregory Morse
 */
public class A117621 extends LambdaSequence {

  /** Construct the sequence. */
  public A117621() {
    super(1, A117621::doublePerfect);
  }

  private static final A002033 PERFECT = new A002033();

  private static Z doublePerfect(final long n) {
    if (n == 1) {
      return Z.ZERO;
    }
    final long w = n - 1;
    final Z all = PERFECT.a(w - 1);
    return w % 4 == 0 ? all.subtract(PERFECT.a(w / 4 - 1)) : all;
  }
}
