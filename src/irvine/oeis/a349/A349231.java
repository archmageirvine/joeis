package irvine.oeis.a349;

import irvine.oeis.a005.A005117;
import irvine.oeis.a264.A264046;

/**
 * A349231 Numbers k such that k and k+4 are consecutive squarefree numbers.
 * @author Gregory Morse
 */
public class A349231 extends A264046 {

  /** Construct the sequence. */
  public A349231() {
    super(new A005117(), 4);
  }
}
