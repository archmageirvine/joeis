package irvine.oeis.a387;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A387532 Numbers k in A005117 such that k+1 is in A001694.
 * @author Gregory Morse
 */
public class A387532 extends FilterSequence {

  /** Construct the sequence. */
  public A387532() {
    super(1, new SimpleTransformSequence(new A001694().skip(), t -> t.subtract(1)), SQUAREFREE);
  }
}
