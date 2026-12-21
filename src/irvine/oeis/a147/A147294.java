package irvine.oeis.a147;

import irvine.oeis.a039.A039599;
import irvine.oeis.triangle.ColumnScaledEigentriangle;

/**
 * A147294 Eigentriangle, row sums = A125275.
 * @author Gregory Morse
 */
public class A147294 extends ColumnScaledEigentriangle {

  /** Construct the sequence. */
  public A147294() {
    super(1, new A039599());
  }
}
