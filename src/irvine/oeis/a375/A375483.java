package irvine.oeis.a375;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A375483 Number of nonabelian groups of order m where m is the n-th squarefree number.
 * @author Gregory Morse
 */
public class A375483 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A375483() {
    super(new A375491(), n -> n.subtract(1));
  }
}
