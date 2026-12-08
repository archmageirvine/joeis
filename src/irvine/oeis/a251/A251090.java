package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.oeis.a098.A098548;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251090 Squarefree kernel of A098548(n).
 * @author Gregory Morse
 */
public class A251090 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251090() {
    super(1, new A098548(), Functions.RAD::z);
  }
}
