package irvine.oeis.a118;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A118681 Numbers that contain a single zero in bases 2 and 10.
 * @author Gregory Morse
 */
public class A118681 extends FilterSequence {

  /** Construct the sequence. */
  public A118681() {
    super(1, new A001477(), k -> ZUtils.digitCounts(k)[0] == 1 && ZUtils.digitCounts(k, 2)[0] == 1);
  }
}
