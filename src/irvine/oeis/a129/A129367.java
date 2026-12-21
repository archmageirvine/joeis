package irvine.oeis.a129;

import irvine.oeis.a002.A002415;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A129367 Triangle T(n, k) = A002415(n-k+3)*A002415(k+3), read by rows.
 * @author Gregory Morse
 */
public class A129367 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A129367() {
    super(0, new A002415().skip(3), new A002415().skip(3));
  }
}
