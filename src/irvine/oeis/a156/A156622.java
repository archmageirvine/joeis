package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.a061.A061418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A156622 Values of register a when register b becomes 0 for the two-register machine {i[1], i[1], i[1], d[2,1], d[1,6], i[2], d[1,5], d[2,3]}.
 * @author Gregory Morse
 */
public class A156622 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A156622() {
    super(1, new A061418(), v -> Z.valueOf(3).multiply(v).subtract(5));
  }
}
