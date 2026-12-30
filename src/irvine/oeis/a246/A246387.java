package irvine.oeis.a246;

import irvine.oeis.triangle.Product;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A246387 Row sums of triangular matrix defined by exp(L) where L(n,k) = C(2*n, 2*k+1) for n&gt;=0, k=0..n.
 * @author Gregory Morse
 */
public class A246387 extends RowSumSequence {

  /** Construct the sequence. */
  public A246387() {
    super(0, new Product(new A246381(), new A246381()));
  }
}
