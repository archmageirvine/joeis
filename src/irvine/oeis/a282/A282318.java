package irvine.oeis.a282;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a005.A005117;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;

/**
 * A282318 Number of ways of writing n as a sum of a prime and a nonprime squarefree number.
 * @author Gregory Morse
 */
public class A282318 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A282318() {
    super(0, false, SparseSupports.of(new A000040()), SparseSupports.of(new FilterSequence(1, new A005117(), k -> !k.isProbablePrime())));
  }
}
