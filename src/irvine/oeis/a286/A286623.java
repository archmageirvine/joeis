package irvine.oeis.a286;

import irvine.oeis.triangle.Transpose;

/**
 * A286623 Square array A(n,k) = A276943(n,k)/A002110(n-1), read by descending antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A286623 extends Transpose {

  /** Construct the sequence. */
  public A286623() {
    super(1, new A286625());
  }
}
