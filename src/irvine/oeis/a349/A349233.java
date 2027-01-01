package irvine.oeis.a349;

import irvine.oeis.a004.A004709;
import irvine.oeis.a264.A264046;

/**
 * A349233 Numbers k such that k and k+2 are consecutive cubefree numbers.
 * @author Gregory Morse
 */
public class A349233 extends A264046 {

  /** Construct the sequence. */
  public A349233() {
    super(new A004709(), 2);
  }
}
