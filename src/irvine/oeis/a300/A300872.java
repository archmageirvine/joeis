package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A300872 a(n) = A300871(n) / (n*(n+1)/2).
 * @author Gregory Morse
 */
public class A300872 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A300872() {
    super(1, new A300871(), (n, k) -> k.divide(Functions.TRIANGULAR.z(n)));
  }
}
