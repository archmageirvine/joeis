package irvine.oeis.a331;

import irvine.math.z.Negabinary;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331831 Numbers k such that k and k + 1 are both negabinary odious numbers.
 * @author Gregory Morse
 */
public class A331831 extends FilterSequence {

  /** Construct the sequence. */
  public A331831() {
    super(new A000027(), n -> (Negabinary.bits(n).bitCount() & 1) == 1
      && (Negabinary.bits(n.add(1)).bitCount() & 1) == 1);
  }
}
