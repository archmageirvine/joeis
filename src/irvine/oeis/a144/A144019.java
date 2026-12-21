package irvine.oeis.a144;

import irvine.oeis.a000.A000129;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144019 Eigentriangle read by rows, T(n,k) = A000129(n-k+1)*A006190(k).
 * @author Gregory Morse
 */
public class A144019 extends Eigentriangle {

  /** Construct the sequence. */
  public A144019() {
    super(1, new A000129().skip(1), Input.COLUMN);
  }
}
