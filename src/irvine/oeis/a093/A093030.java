package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.a087.A087999;

/**
 * A093030 Largest palindromic divisor of n.
 * @author Gregory Morse
 */
public class A093030 extends A087999 {

  /** Construct the sequence. */
  public A093030() {
    super(Z::max);
  }
}
