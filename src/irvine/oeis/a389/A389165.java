package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389165 a(n) is the squarefree part of the numbers satisfying Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A389165 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389165() {
    super(1, new A228058(), Functions.CORE::z);
  }
}
