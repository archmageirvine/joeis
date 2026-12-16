package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193903 Mirror of the triangle A193902.
 * @author Gregory Morse
 */
public class A193903 extends Transpose {

  /** Construct the sequence. */
  public A193903() {
    super(new A193902());
  }
}
