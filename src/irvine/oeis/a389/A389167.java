package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389167 Largest squarefree number dividing the numbers satisfying Euler's condition for odd perfect numbers: a(n) = A007947(A228058(n)).
 * @author Gregory Morse
 */
public class A389167 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389167() {
    super(1, new A228058(), Functions.RAD::z);
  }
}
