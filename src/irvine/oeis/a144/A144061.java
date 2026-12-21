package irvine.oeis.a144;

import irvine.oeis.a109.A109128;
import irvine.oeis.triangle.ColumnScaledEigentriangle;

/**
 * A144061 Eigentriangle generated from A109128, row sums = expansion of {2(exp(x)-1)}.
 * @author Gregory Morse
 */
public class A144061 extends ColumnScaledEigentriangle {

  /** Construct the sequence. */
  public A144061() {
    super(1, new A109128());
  }
}
