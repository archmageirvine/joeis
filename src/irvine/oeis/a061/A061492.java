package irvine.oeis.a061;

import irvine.math.z.Z;

/**
 * A061492 a(1) = 8, a(n) = least number such that the concatenation a(n)a(n-1)...a(1) is a cube.
 * @author Gregory Morse
 */
public class A061492 extends A061491 {

  /** Construct the sequence. */
  public A061492() {
    super(Z.TWO);
  }
}
