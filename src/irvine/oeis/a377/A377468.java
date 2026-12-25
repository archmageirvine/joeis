package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a001.A001597;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A377468 Least perfect-power &gt;= n.
 * @author Gregory Morse
 */
public class A377468 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A377468() {
    super(1, new A000027(), new A001597(), Mode.UPPER, Z.ONE);
  }
}
