package irvine.oeis.a402;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046072;
import irvine.oeis.a289.A289383;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A402651 a(n) = A289383(A046072(n)); for n &gt;= 3, number of prime races modulo n.
 * @author Gregory Morse
 */
public class A402651 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A402651() {
    super(1, DirectSequence.create(new A289383()), new A046072());
  }
}
