package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A250476 Permutation of natural numbers: a(n) = A249826(A249823(n)).
 * @author Gregory Morse
 */
public class A250476 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A250476() {
    super(1, new A250475(), Z.ONE);
  }
}
