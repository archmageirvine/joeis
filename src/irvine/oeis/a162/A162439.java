package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.CompositionRankTransform;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;

/**
 * A162439 Write down the binary representation of n. Partition the string which is this binary representation by placing a '+' just left of every 1. Add the resulting base 2 numbers. a(n) = decimal equivalent of this sum.
 * @author Gregory Morse
 */
public class A162439 extends CompositionRankTransform {

  protected A162439(final int offset, final Sequence seq) {
    super(offset, seq, parts -> {
      Z sum = Z.ZERO;
      for (final int part : parts) {
        sum = sum.add(Z.ONE.shiftLeft(part - 1));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A162439() {
    this(1, new A000027());
  }
}
