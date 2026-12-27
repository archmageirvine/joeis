package irvine.oeis.a334;

import irvine.oeis.a005.A005117;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;

/**
 * A334671 Number of ways to write n as the sum of a squarefree number (A005117) and a square (A000290).
 * @author Gregory Morse
 */
public class A334671 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A334671() {
    super(1, false, SparseSupports.of(new A005117()), k -> (long) k * k);
  }
}
