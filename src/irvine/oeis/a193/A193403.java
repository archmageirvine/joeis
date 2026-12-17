package irvine.oeis.a193;

import irvine.oeis.a184.A184187;

/**
 * A193403 Triangle read by rows: row n contains the coefficients (of the increasing powers of the variable x) of the matching polynomial of the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A193403 extends A184187 {

  /** Construct the sequence. */
  public A193403() {
    // For a forest the adjacency characteristic polynomial is the matching polynomial.
    super(Type.ADJACENCY);
  }
}
