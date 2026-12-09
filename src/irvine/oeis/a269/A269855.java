package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.a006.A006068;
import irvine.oeis.a252.A252755;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269855 a(0) = 1, a(1) = 2, after which, a(nth_odious_number_larger_than_one(n)) = A250469(a(n)), a(nth_evil_number_larger_than_zero(n)) = 2*a(n).
 * @author Gregory Morse
 */
public class A269855 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269855() {
    super(0, DirectSequence.create(new A252755()), new A006068());
  }
}
