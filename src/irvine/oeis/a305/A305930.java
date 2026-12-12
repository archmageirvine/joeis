package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a000.A000244;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305930 Number of digits '0' in 3^n (in base 10).
 * @author Gregory Morse
 */
public class A305930 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305930() {
    super(new A000244(), n -> Z.valueOf(ZUtils.digitCounts(n)[0]));
  }
}
