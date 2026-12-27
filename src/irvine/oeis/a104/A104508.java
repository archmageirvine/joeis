package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A104508 Absolute row sums of triangle A104505, which is equal to the right-hand side of the triangle A084610 of coefficients in (1+x-x^2)^n.
 * @author Gregory Morse
 */
public class A104508 extends RowSumSequence {

  /** Construct the sequence. */
  public A104508() {
    super(0, new SimpleTransformSequence(new A104505(), Z::abs));
  }
}
