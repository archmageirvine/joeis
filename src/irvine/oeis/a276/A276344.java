package irvine.oeis.a276;

import irvine.oeis.a233.A233275;
import irvine.oeis.a267.A267112;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276344 Permutation of natural numbers: a(1) = 1; a(A005187(1+n)) = A087686(1+a(n)), a(A055938(n)) = A088359(a(n)), where A088359 &amp; A087686 = numbers that occur only once &amp; more than once in A004001.
 * @author Gregory Morse
 */
public class A276344 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276344() {
    super(1, new A267112(), new A233275());
  }
}
