package irvine.oeis.a193;

import irvine.oeis.a184.A184187;

/**
 * A193401 Triangle read by rows: row n contains the coefficients (of the increasing powers of the variable) of the characteristic polynomial of the Laplacian matrix of the rooted tree having Matula-G\u00f6bel number n.
 * @author Gregory Morse
 */
public class A193401 extends A184187 {

  /** Construct the sequence. */
  public A193401() {
    super(Type.LAPLACIAN);
  }
}
