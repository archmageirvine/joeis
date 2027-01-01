package irvine.oeis.a220;

import irvine.oeis.DirectSequence;
import irvine.oeis.a084.A084557;
import irvine.oeis.a130.A130664;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A220662 Irregular table: row n (n&gt;=1) consists of A084556(n) copies of A130664(n).
 * @author Gregory Morse
 */
public class A220662 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A220662() {
    super(1, DirectSequence.create(new A130664()), new A084557());
  }
}
