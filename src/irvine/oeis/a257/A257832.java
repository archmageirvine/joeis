package irvine.oeis.a257;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257832 Squarefree numbers that are k*A005117(k) for some k.
 * @author Gregory Morse
 */
public class A257832 extends FilterSequence {

  /** Construct the sequence. */
  public A257832() {
    super(1, new SimpleTransformSequence(1, new A005117(), (k, t) -> t.multiply(k)), SQUAREFREE);
  }
}
