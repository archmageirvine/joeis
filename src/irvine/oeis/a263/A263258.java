package irvine.oeis.a263;

import irvine.oeis.a049.A049820;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A263258 a(n) = A049820(A263257(n)).
 * @author Gregory Morse
 */
public class A263258 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A263258() {
    super(1, new A263257().skip(1), new A049820()::a);
  }
}
