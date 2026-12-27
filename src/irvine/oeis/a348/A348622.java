package irvine.oeis.a348;

import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a002.A002884;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A348622 Triangular array read by rows: T(n,k) is the number of periodic n X n matrices over GF(2) having rank k, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A348622 extends LambdaTriangle {

  /** Construct the sequence. */
  public A348622() {
    this(new A002884());
  }

  /**
   * Choose the finite field using its general linear group orders.
   * @param orders the orders of GL(n,q) starting at n=0
   */
  public A348622(final Sequence orders) {
    this(DirectSequence.create(orders));
  }

  private A348622(final DirectSequence orders) {
    super(0, (n, k) -> orders.a(n).divide(orders.a(n - k)));
  }
}
