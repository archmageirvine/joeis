package irvine.oeis.a119;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A119909 Numbers n such that n and n^2 written in base 3 are zero-free.
 * @author Gregory Morse
 */
public class A119909 extends FilterSequence {

  /** Construct the sequence. */
  public A119909() {
    super(1, new A000027(), k -> ZUtils.digitCounts(k, 3)[0] == 0 && ZUtils.digitCounts(k.square(), 3)[0] == 0);
  }
}
