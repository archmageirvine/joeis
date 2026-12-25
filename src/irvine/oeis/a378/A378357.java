package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a007.A007916;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A378357 Distance from n to the least non perfect power &gt;= n.
 * @author Gregory Morse
 */
public class A378357 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A378357() {
    super(1, new A000027(), new A007916(), Mode.DISTANCE_UP, Z.ONE);
  }
}
