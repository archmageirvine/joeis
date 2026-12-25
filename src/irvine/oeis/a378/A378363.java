package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a007.A007916;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A378363 Greatest number &lt;= n that is 1 or not a perfect-power.
 * @author Gregory Morse
 */
public class A378363 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A378363() {
    super(1, new A000027(), new A007916(), Mode.LOWER, Z.ONE);
  }
}
