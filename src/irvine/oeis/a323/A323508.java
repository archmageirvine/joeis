package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A323508 a(n) = A323505(A156552(n)).
 * @author Gregory Morse
 */
public class A323508 extends CachedSequence {

  /** Construct the sequence. */
  public A323508() {
    super(1, n -> {
      Z word = DoudnaTree.rank(n);
      Z value = Z.ONE;
      while (!word.isZero()) {
        final int zeros = word.getLowestSetBit();
        if (zeros > 0) {
          value = value.shiftLeft(zeros);
          word = word.shiftRight(zeros);
        } else {
          final Z next = word.add(1);
          value = value.multiply(next.getLowestSetBit() + (next.bitCount() == 1 ? 1 : 2));
          word = word.divide2();
        }
      }
      return value;
    });
  }
}
