package irvine.oeis.a353;

import irvine.oeis.a003.A003961;
import irvine.oeis.a126.A126760;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353420 a(n) = A126760(A003961(n)).
 * @author Gregory Morse
 */
public class A353420 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353420() {
    super(1, new A003961(), new A126760()::a);
  }
}
