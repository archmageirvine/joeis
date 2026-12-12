package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.a252.A252755;
import irvine.oeis.a267.A267111;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269851 a(0) = 1, a(A087686(1+n)) = 2*a(n), a(A088359(n)) = A250469(a(n)), where A088359 and A087686 = numbers that occur only once (resp. more than once) in A004001.
 * @author Gregory Morse
 */
public class A269851 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269851() {
    super(0, DirectSequence.create(new A252755()), new A267111(), null, 1);
  }
}
