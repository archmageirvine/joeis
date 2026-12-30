package irvine.oeis.a375;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a013.A013929;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A375707 First differences minus 1 of nonsquarefree numbers.
 * @author Gregory Morse
 */
public class A375707 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A375707() {
    super(1, new DifferenceSequence(new A013929()), d -> d.subtract(1));
  }
}
