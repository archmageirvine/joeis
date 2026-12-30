package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.a001.A001425;

/**
 * A038016 Number of pointed (distinguished element) commutative groupoids.
 * @author Gregory Morse
 */
public class A038016 extends A001425 {

  /** Construct the sequence. */
  public A038016() {
    setOffset(1);
    super.next();
  }

  @Override
  protected Z fix(final int[] s) {
    // The distinguished element must be a fixed point.
    return super.fix(s).multiply(s[1]);
  }
}
