package irvine.oeis.a144;

import irvine.oeis.a002.A002321;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A144032 Triangle read by rows: T(n,k) = A002321(n-k+1)*A144031(k-1).
 * @author Gregory Morse
 */
public class A144032 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A144032() {
    super(1, new A002321(), new A144031().prepend(1));
  }
}
