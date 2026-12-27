package irvine.oeis.a280;

import irvine.oeis.a000.A000009;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;

/**
 * A280386 Number of ways to write n as the sum of two squares and a term of A000009.
 * @author Gregory Morse
 */
public class A280386 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A280386() {
    super(1, true, SparseSupports.of(new A000009()));
  }
}
