package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193918 Mirror of the triangle A193917.
 * @author Gregory Morse
 */
public class A193918 extends Transpose {

  /** Construct the sequence. */
  public A193918() {
    super(new A193917());
  }
}
