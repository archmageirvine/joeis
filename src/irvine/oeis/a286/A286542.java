package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a285.A285332;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286542 a(n) = A046523(A285332(n)).
 * @author Gregory Morse
 */
public class A286542 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286542() {
    super(0, DirectSequence.create(new A046523()), new A285332());
  }
}
