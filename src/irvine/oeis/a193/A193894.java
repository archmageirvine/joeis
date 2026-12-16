package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193894 Mirror of the triangle A193893.
 * @author Gregory Morse
 */
public class A193894 extends Transpose {

  /** Construct the sequence. */
  public A193894() {
    super(new A193893());
  }
}
