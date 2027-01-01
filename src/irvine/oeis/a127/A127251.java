package irvine.oeis.a127;

import irvine.oeis.triangle.Inverse;

/**
 * A127251 Inverse of number triangle A127249.
 * @author Gregory Morse
 */
public class A127251 extends Inverse {

  /** Construct the sequence. */
  public A127251() {
    super(0, new A127249());
  }
}
