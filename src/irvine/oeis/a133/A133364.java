package irvine.oeis.a133;

import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001694;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;

/**
 * A133364 Number of ways of writing n as a sum of a prime and a square-full number.
 * @author Gregory Morse
 */
public class A133364 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A133364() {
    super(1, false, SparseSupports.of(new A000040()), SparseSupports.of(new A001694()));
  }
}
