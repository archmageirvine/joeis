package irvine.oeis.a276;

import irvine.oeis.a233.A233276;
import irvine.oeis.a267.A267111;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276343 Permutation of natural numbers: a(1) = 1, a(A087686(1+n)) = A005187(1+a(n)), a(A088359(n)) = A055938(a(n)), where A088359 &amp; A087686 = numbers that occur only once &amp; more than once in A004001.
 * @author Gregory Morse
 */
public class A276343 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276343() {
    super(1, new A233276(), new A267111());
  }
}
