package irvine.oeis.a282;

import irvine.oeis.a000.A000040;
import irvine.oeis.a006.A006881;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;

/**
 * A282192 Number of ways of writing n as a sum of a prime and a squarefree semiprime.
 * @author Gregory Morse
 */
public class A282192 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A282192() {
    super(0, false, SparseSupports.of(new A000040()), SparseSupports.of(new A006881()));
  }
}
