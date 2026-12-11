package irvine.oeis.a180;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A180601 Number of occurrences of the digit(s) with smallest frequency in the n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A180601 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A180601() {
    super(1, new A000045().skip(), k -> Z.valueOf(Arrays.stream(ZUtils.digitCounts(k)).min().orElse(0)));
  }
}
