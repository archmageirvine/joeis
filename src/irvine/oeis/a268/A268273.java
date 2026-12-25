package irvine.oeis.a268;

import irvine.math.z.Negabinary;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A268273 Negabinary odious numbers (see comment).
 * @author Gregory Morse
 */
public class A268273 extends FilterSequence {

  /** Construct the sequence. */
  public A268273() {
    super(new A000027(), n -> (Negabinary.bits(n).bitCount() & 1) != 0);
  }
}
