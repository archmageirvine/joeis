package irvine.oeis.a188;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A188201 The least base-n Keith number &gt;= n.
 * @author Gregory Morse
 */
public class A188201 extends LambdaSequence {

  /** Construct the sequence. */
  public A188201() {
    super(2, n -> {
      final Z base = Z.valueOf(n);
      Z best = base.subtract(1);
      Z u = Z.ONE;
      Z v = Z.TWO;
      // The seed (1, n - 1) reaches 2n - 1 after two sums.
      // Thus only seeds (1, d) can improve it.
      while (u.compareTo(base) <= 0) {
        final Z[] qr = base.subtract(u).divideAndRemainder(v.subtract(1));
        if (qr[1].isZero()) {
          best = best.min(qr[0]);
        }
        final Z next = u.add(v);
        u = v;
        v = next;
      }
      return base.add(best);
    });
  }
}
