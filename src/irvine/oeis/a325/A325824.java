package irvine.oeis.a325;

import irvine.factor.util.EulerianDivisorSums;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325824 a(n) = A325814(A228058(n)).
 * @author Gregory Morse
 */
public class A325824 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A325824() {
    super(1, new A228058(), EulerianDivisorSums::nonunitaryComplement);
  }
}
