package irvine.oeis.a243;

import irvine.oeis.DirectSequence;
import irvine.oeis.a127.A127301;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A243493 Value of Matula-Goebel signature at the fixed points of A069787: a(n) = A127301(A243490(n)).
 * @author Gregory Morse
 */
public class A243493 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A243493() {
    super(0, new A243490(), DirectSequence.create(new A127301())::a);
  }
}
