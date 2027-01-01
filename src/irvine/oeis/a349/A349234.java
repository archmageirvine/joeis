package irvine.oeis.a349;

import irvine.oeis.a004.A004709;
import irvine.oeis.a264.A264046;

/**
 * A349234 Numbers k such that k and k+3 are consecutive cubefree numbers.
 * @author Gregory Morse
 */
public class A349234 extends A264046 {

  /** Construct the sequence. */
  public A349234() {
    super(new A004709(), 3);
  }
}
