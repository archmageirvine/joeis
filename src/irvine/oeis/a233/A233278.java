package irvine.oeis.a233;

import irvine.oeis.a054.A054429;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A233278 a(0)=0, a(1)=1, after which a(2n) = A055938(a(n)), a(2n+1) = A005187(1+a(n)).
 * @author Gregory Morse
 */
public class A233278 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A233278() {
    super(0, new A233276(), new A054429(), null, 0);
  }
}
