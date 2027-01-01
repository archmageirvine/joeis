package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a091.A091191;

/**
 * A378742 Primitively abundant numbers k for which A378664(k) = 6, where A378664 is the greatest divisor d of n such that sigma(d) &lt;= 2*d &lt; A003961(d), or 1 if no such divisor exists.
 * @author Gregory Morse
 */
public class A378742 extends FilterSequence {

  private static final A378664 A664 = new A378664();

  /** Construct the sequence. */
  public A378742() {
    super(1, new A091191(), n -> n.mod(6) == 0 && A664.a(n).equals(Z.SIX));
  }
}
