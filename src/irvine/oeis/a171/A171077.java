package irvine.oeis.a171;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A171077 Numbers that are multiples of 28 and contain both a 4 and a 7.
 * @author Gregory Morse
 */
public class A171077 extends FilterSequence {

  /** Construct the sequence. */
  public A171077() {
    super(1, new A000027(), k -> k.mod(28) == 0 && ZUtils.digitCounts(k)[4] > 0 && ZUtils.digitCounts(k)[7] > 0);
  }
}
