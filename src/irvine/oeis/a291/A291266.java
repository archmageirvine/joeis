package irvine.oeis.a291;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A291266 Numbers that contain at least 3 identical digits.
 * @author Gregory Morse
 */
public class A291266 extends FilterSequence {

  /** Construct the sequence. */
  public A291266() {
    super(1, new A000027(), k -> java.util.Arrays.stream(ZUtils.digitCounts(k)).anyMatch(c -> c >= 3));
  }
}
