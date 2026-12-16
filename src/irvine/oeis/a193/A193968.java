package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193968 Mirror of the triangle A193967.
 * @author Gregory Morse
 */
public class A193968 extends Transpose {

  /** Construct the sequence. */
  public A193968() {
    super(new A193967());
  }
}
