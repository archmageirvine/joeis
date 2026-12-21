package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.transform.InvertTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A357401 Coefficients in the power series expansion of 1/Sum_{n=-oo..+oo} n * x^(2*n+1) * (1 - x^n)^(n+1).
 * @author Gregory Morse
 */
public class A357401 extends InvertTransform {

  /** Construct the sequence. */
  public A357401() {
    super(0, new SimpleTransformSequence(0, new A357406(), Z::negate));
    setOffset(1);
  }
}
