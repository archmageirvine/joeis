package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A300589 a(n) = A300617(n) / (n*(n+1)/2) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300589 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A300589() {
    super(1, new A300617(), (n, k) -> k.divide(Functions.TRIANGULAR.z(n)));
  }
}
