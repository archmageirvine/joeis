package irvine.oeis.a159;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A159353 a(n) = the smallest positive integer such that a(n)*(2^n - 2) is a multiple of n.
 * @author Gregory Morse
 */
public class A159353 extends LambdaSequence {

  /** Construct the sequence. */
  public A159353() {
    super(1, n -> new Q(Z.ONE.shiftLeft(n).subtract(2), n).den());
  }
}
