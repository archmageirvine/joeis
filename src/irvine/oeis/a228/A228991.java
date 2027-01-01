package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005117;

/**
 * A228991 Primes p such that the p-th squarefree number is prime.
 * @author Gregory Morse
 */
public class A228991 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A228991() {
    super(1, 1, new A005117(), (k, v) -> v.isProbablePrime() && Z.valueOf(k).isProbablePrime());
  }
}
