package irvine.oeis.a187;

import irvine.oeis.triangle.DivisorRows;

/**
 * A187207 Irregular triangle read by rows in which row n lists the k=A000005(n) divisors of n in decreasing order, followed by the lists of their absolute differences up to order k-1.
 * @author Gregory Morse
 */
public class A187207 extends DivisorRows {

  /** Construct the sequence. */
  public A187207() {
    super(1, 1, n -> differenceTriangle(divisors(n)));
  }
}
