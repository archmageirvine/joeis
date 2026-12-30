package irvine.oeis.a275;

import irvine.oeis.a273.A273673;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A275723 Square array A(n,k) = prime factorization of n (= 1..) completely reduced by factorial base representation of k (= 0..), read by descending antidiagonals as A(1,0), A(1,1), A(2,0), A(1,2), A(2,1), A(3,0), etc. See the Comments section for the meaning of reduction in this context.
 * @author Gregory Morse
 */
public class A275723 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A275723() {
    super(1, (n, k) -> A273673.reduce(n, k - 1, true));
  }
}
