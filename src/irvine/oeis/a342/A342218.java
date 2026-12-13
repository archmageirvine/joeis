package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.StringUtils;

/**
 * A342218 The n-th and a(n)-th points of the Peano curve (A163528, A163529) are symmetrical with respect to the line X=Y.
 * @author Gregory Morse
 */
public class A342218 extends LambdaSequence {

  /** Construct the sequence. */
  public A342218() {
    super(0, n -> new Z(StringUtils.translate(Long.toString(n, 9), "012345678", "056741238"), 9));
  }
}
