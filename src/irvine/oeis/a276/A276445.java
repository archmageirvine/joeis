package irvine.oeis.a276;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003188;
import irvine.oeis.a267.A267111;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276445 Permutation of natural numbers: a(1) = 1, a(A087686(n)) = A001969(1+a(n-1)), a(A088359(n)) = A000069(1+a(n)), where A088359 &amp; A087686 = numbers that occur only once &amp; more than once in A004001, and A000069 &amp; A001969 are odious &amp; evil numbers.
 * @author Gregory Morse
 */
public class A276445 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276445() {
    super(1, DirectSequence.create(new A003188()), new A267111());
  }
}
