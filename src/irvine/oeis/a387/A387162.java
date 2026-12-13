package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a228.A228058;

/**
 * A387162
 * @author Gregory Morse
 */
public class A387162 extends FilterSequence {

  private static boolean accept(final Z n) {
    final Z s = Functions.SIGMA1.z(n);
    return s.add(n).mod(3) == 0 && Functions.VALUATION.i(n, 3) == Functions.VALUATION.i(s, 3);
  }

  /** Construct the sequence. */
  public A387162() {
    super(1, new A228058(), A387162::accept);
  }
}
