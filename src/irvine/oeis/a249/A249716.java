package irvine.oeis.a249;

import irvine.math.z.Binomial;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249716 The least nonsquarefree number on row n of Pascal's triangle, or 1 if all the terms on that row are squarefree.
 * @author Gregory Morse
 */
public class A249716 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249716() {
    super(0, new A249442(), (n, k) -> Binomial.binomial(n, k.intValueExact()));
  }
}
