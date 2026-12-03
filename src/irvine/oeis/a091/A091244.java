package irvine.oeis.a091;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091244 Number of irreducible polynomials between successive reducible GF(2)[X]-polynomials.
 * @author Gregory Morse
 */
public class A091244 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091244() {
    super(1, new DifferenceSequence(new A091242()), n -> n.subtract(1));
  }
}
