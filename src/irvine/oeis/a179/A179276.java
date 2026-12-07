package irvine.oeis.a179;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003586;
import irvine.oeis.a071.A071521;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A179276 Largest 3-smooth number &lt;= n.
 * @author Gregory Morse
 */
public class A179276 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A179276() {
    super(1, DirectSequence.create(new A003586()), new A071521());
  }
}
