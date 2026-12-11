package irvine.oeis.a319;

import irvine.oeis.a005.A005117;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319246 Sum of prime indices of the n-th squarefree number.
 * @author Gregory Morse
 */
public class A319246 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319246() {
    super(1, new A005117(), new A056239()::a);
  }
}
