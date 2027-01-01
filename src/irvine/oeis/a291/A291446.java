package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A291446 Squarefree triprimes of the form p*q*r such that p + q + r + 1 is prime.
 * @author Gregory Morse
 */
public class A291446 extends FilterSequence {

  /** Construct the sequence. */
  public A291446() {
    super(1, new A005117(), n -> Functions.OMEGA.i(n) == 3 && Functions.SOPF.z(n).add(1).isProbablePrime());
  }
}
