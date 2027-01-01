package irvine.oeis.a349;

import irvine.oeis.a005.A005117;
import irvine.oeis.a264.A264046;

/**
 * A349230 Numbers k such that k and k+3 are consecutive squarefree numbers.
 * @author Gregory Morse
 */
public class A349230 extends A264046 {

  /** Construct the sequence. */
  public A349230() {
    super(new A005117(), 3);
  }
}
