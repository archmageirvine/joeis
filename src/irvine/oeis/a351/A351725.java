package irvine.oeis.a351;

import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A351725 Table T(n,k) read by rows: number of partitions of n into k parts of size 1, 5, 10 or 25.
 * @author Gregory Morse
 */
public class A351725 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A351725() {
    super(k -> k == 1 || k == 5 || k == 10 || k == 25, false, true);
  }
}
