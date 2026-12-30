package irvine.oeis.a249;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249718 The largest prime whose square divides the first nonsquarefree number on row n of Pascal's triangle, 1 if all terms on that row are squarefree.
 * @author Gregory Morse
 */
public class A249718 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249718() {
    super(0, new A249716(), t -> Functions.GPF.z(t.divide(Functions.RAD.z(t))));
  }
}
