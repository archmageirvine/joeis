package irvine.oeis.a285;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A285803 Numbers k such that both k and 2k contain the digit 7.
 * @author Gregory Morse
 */
public class A285803 extends FilterSequence {

  /** Construct the sequence. */
  public A285803() {
    super(1, new A000027(), k -> ZUtils.digitCounts(k)[7] > 0 && ZUtils.digitCounts(k.multiply2())[7] > 0);
  }
}
