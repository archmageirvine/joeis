package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a007.A007916;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A378358 Least non-perfect-power &gt;= n.
 * @author Gregory Morse
 */
public class A378358 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A378358() {
    super(1, new A000027(), new A007916(), Mode.UPPER, Z.ONE);
  }
}
