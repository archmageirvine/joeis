package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001597;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A378035 Greatest perfect power &lt; prime(n).
 * @author Gregory Morse
 */
public class A378035 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A378035() {
    super(1, new A000040(), new A001597(), Mode.LOWER, Z.ONE);
  }
}
