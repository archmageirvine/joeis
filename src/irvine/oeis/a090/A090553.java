package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090553 Sigma(A090552(n)).
 * @author Gregory Morse
 */
public class A090553 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A090553() {
    super(1, new A090552(), k -> Functions.SIGMA1.z(k));
  }
}
