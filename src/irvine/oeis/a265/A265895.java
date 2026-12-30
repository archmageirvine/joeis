package irvine.oeis.a265;

import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A265895 Square array: A(row,col) = A263273(A265345(row,col)) = 2^row * A263273(A265341(col)).
 * @author Gregory Morse
 */
public class A265895 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A265895() {
    super(1, (n, k) -> A265910.reverse(k - 1L).multiply2().add(1).shiftLeft(n - 1));
  }
}
