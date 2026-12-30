package irvine.oeis.a076;

import irvine.oeis.a034.A034365;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A076894 Number of inequivalent linear projective ternary codes of length n (i.e., with distinct columns and without zero columns). Also the number of nonisomorphic simple ternary matroids on an n-set.
 * @author Gregory Morse
 */
public class A076894 extends RowSumSequence {

  /** Construct the sequence. */
  public A076894() {
    super(1, new A034365());
  }
}
