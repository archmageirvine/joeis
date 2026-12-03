package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.oeis.a225.A225546;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335914 a(n) = A038040(A225546(n)).
 * @author Gregory Morse
 */
public class A335914 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335914() {
    super(1, new A225546(), n -> n.multiply(Functions.SIGMA0.z(n)));
  }
}
