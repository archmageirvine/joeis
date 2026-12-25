package irvine.oeis.a243;

import irvine.oeis.DirectSequence;
import irvine.oeis.a127.A127301;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A243496 Matula-Goebel signature computed for the oriented trees that stay same when "deep-rotated": a(n) = A127301(A243495(n)), listed in the same order as those tree are encoded in A014486.
 * @author Gregory Morse
 */
public class A243496 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A243496() {
    super(0, new A243495(), DirectSequence.create(new A127301())::a);
  }
}
