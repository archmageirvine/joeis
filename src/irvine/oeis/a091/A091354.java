package irvine.oeis.a091;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A091354 Row sums of the matrix cube of triangle A091351, in which the k-th column lists the row sums of A091351^k (the k-th power of A091351 when considered as a lower triangular matrix).
 * (the k-th power of A091351 when considered as a lower triangular matrix).
 * @author Gregory Morse
 */
public class A091354 extends TriangleSelector {

  /** Construct the sequence. */
  public A091354() {
    super(0, new A091351(), 0, n -> new int[] {n + 3, 3});
  }
}
