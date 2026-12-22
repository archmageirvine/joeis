package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a003.A003188;
import irvine.oeis.a054.A054429;

/**
 * A154436 Permutation of nonnegative integers induced by Lamplighter group generating wreath recursion, variant 1: a = s(a,b), b = (a,b), starting from the state a.
 * @author Gregory Morse
 */
public class A154436 extends LambdaSequence {

  /** Construct the sequence. */
  public A154436() {
    this(DirectSequence.create(new A003188()), DirectSequence.create(new A054429()));
  }

  private A154436(final DirectSequence a003188, final DirectSequence a054429) {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ZERO : a054429.a(a003188.a(a054429.a(Z.valueOf(n)))));
  }
}
