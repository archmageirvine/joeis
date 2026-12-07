package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.oeis.a289.A289234;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346101 "Inverted variant" of A276086: a(n) = A276086(A289234(n)).
 * @author Gregory Morse
 */
public class A346101 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346101() {
    super(0, new A289234(), Functions.PRIMORIAL_BASE_EXP::z);
  }
}
