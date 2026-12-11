package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138468 Number of even digits in Fibonacci numbers.
 * @author Gregory Morse
 */
public class A138468 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138468() {
    super(0, new A000045(), k -> {
      final int[] c = ZUtils.digitCounts(k);
      return Z.valueOf(c[0] + c[2] + c[4] + c[6] + c[8]);
    });
  }
}
