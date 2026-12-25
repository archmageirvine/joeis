package irvine.oeis.a243;

import irvine.oeis.DirectSequence;
import irvine.oeis.a069.A069787;
import irvine.oeis.a127.A127301;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A243491 Matula-Goebel signature computed for trees rearranged by Catalan automorphism *A069787: a(n) = A127301(A069787(n)).
 * @author Gregory Morse
 */
public class A243491 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A243491() {
    super(0, new A069787(), DirectSequence.create(new A127301())::a);
  }
}
