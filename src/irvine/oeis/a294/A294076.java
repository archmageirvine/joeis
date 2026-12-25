package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.a001.A001597;
import irvine.oeis.a007.A007588;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A294076 Absolute difference between n-th stella octangula number (A007588) and the nearest perfect power (A001597).
 * @author Gregory Morse
 */
public class A294076 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A294076() {
    super(0, new A007588(), new A001597(), Mode.NEAREST, Z.ONE);
  }
}
