package irvine.oeis.a267;

import irvine.oeis.DirectSequence;
import irvine.oeis.a087.A087686;
import irvine.oeis.a088.A088359;
import irvine.oeis.transform.BinaryTreeDecodingSequence;

/**
 * A267112 Permutation of natural numbers: a(1) = 1; a(2n) = A087686(1+a(n)), a(2n+1) = A088359(a(n)), where A088359 and A087686 = numbers that occur only once (resp. more than once) in A004001.
 * @author Gregory Morse
 */
public class A267112 extends BinaryTreeDecodingSequence {

  /** Construct the sequence. */
  public A267112() {
    super(1, DirectSequence.create(new A087686()), DirectSequence.create(new A088359()));
  }
}
