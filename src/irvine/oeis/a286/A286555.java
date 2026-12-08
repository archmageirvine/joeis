package irvine.oeis.a286;

import irvine.oeis.a003.A003188;
import irvine.oeis.a252.A252753;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A286555 Permutation of natural numbers: a(n) = A252753(A003188(n)).
 * @author Gregory Morse
 */
public class A286555 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A286555() {
    super(0, new A003188(), new A252753()::a);
  }
}
