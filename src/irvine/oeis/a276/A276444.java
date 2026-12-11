package irvine.oeis.a276;

import irvine.oeis.DirectSequence;
import irvine.oeis.a006.A006068;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276444 Permutation of natural numbers: a(1) = 1; a(A001969(1+n)) = A088359(a(n)), a(A000069(1+n)) = A087686(1+a(n)), where A088359 &amp; A087686 = numbers that occur only once &amp; more than once in A004001, and A000069 &amp; A001969 are odious &amp; evil numbers.
 * @author Gregory Morse
 */
public class A276444 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276444() {
    super(1, DirectSequence.create(new A276442()), new A006068());
  }
}
