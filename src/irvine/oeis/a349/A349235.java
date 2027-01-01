package irvine.oeis.a349;

import irvine.oeis.a004.A004709;
import irvine.oeis.a264.A264046;

/**
 * A349235 Numbers k such that k and k+4 are consecutive cubefree numbers.
 * @author Gregory Morse
 */
public class A349235 extends A264046 {

  /** Construct the sequence. */
  public A349235() {
    super(new A004709(), 4);
  }
}
