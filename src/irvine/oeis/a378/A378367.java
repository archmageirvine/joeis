package irvine.oeis.a378;

import irvine.oeis.DirectSequence;
import irvine.oeis.a356.A356068;
import irvine.oeis.a361.A361102;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A378367 Greatest non prime power &lt;= n, allowing 1.
 * @author Gregory Morse
 */
public class A378367 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A378367() {
    super(1, DirectSequence.create(new A361102()), new A356068());
  }
}
