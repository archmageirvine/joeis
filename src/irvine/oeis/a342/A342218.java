package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.StringUtils;

/**
 * A342218
 * @author Gregory Morse
 */
public class A342218 extends LambdaSequence {

  /** Construct the sequence. */
  public A342218() {
    super(0, n -> new Z(StringUtils.translate(Long.toString(n, 9), "012345678", "056741238"), 9));
  }
}
