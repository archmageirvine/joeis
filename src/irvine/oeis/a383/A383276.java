package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A383276 Numbers of the form A034444(k) * k.
 * @author Gregory Morse
 */
public class A383276 extends FilterSequence {

  /** Construct the sequence. */
  public A383276() {
    super(1, new A000027(), m -> {
      final int e = m.getLowestSetBit();
      final int r = Functions.OMEGA.i(m.makeOdd());
      return e == r || e > r + 1;
    });
  }
}
