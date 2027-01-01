package irvine.oeis.a399;

import irvine.oeis.a375.A375072;
import irvine.oeis.transform.ConsecutiveIntegerRuns;

/**
 * A399087 Numbers k such that k and k+1 are both biquadratefree numbers that are not cubefree (A375072).
 * @author Gregory Morse
 */
public class A399087 extends ConsecutiveIntegerRuns {

  /** Construct the sequence. */
  public A399087() {
    super(new A375072(), 2);
  }
}
