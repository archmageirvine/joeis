package irvine.oeis.a384;

import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007947;
import irvine.oeis.a020.A020513;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A384765 a(n) is the rad(n)-th cyclotomic polynomial evaluated at x = -1.
 * @author Gregory Morse
 */
public class A384765 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A384765() {
    super(1, DirectSequence.create(new A020513()), new A007947());
  }
}
