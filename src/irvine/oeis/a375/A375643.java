package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000045;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;

/**
 * A375643 Numbers that are the sum of a prime and a Fibonacci number in exactly one way.
 * @author Gregory Morse
 */
public class A375643 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375643() {
    super(1, 0, new SparseAdditiveCounts(0, false,
      SparseSupports.of(new A000040()), SparseSupports.of(new A000045())), Z.ONE);
  }
}
