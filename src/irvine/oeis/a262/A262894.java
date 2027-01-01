package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A262894 a(n) = A262888(n) - A262889(n).
 * @author Gregory Morse
 */
public class A262894 extends Combiner {

  /** Construct the sequence. */
  public A262894() {
    super(0, new A262888(), new A262889(), Z::subtract);
  }
}
