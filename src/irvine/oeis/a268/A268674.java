package irvine.oeis.a268;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A268674 a(1) = 1, after which, for odd numbers: a(n) = A078898(n)-th number k for which A055396(k) = A055396(n)-1, and for even numbers: a(n) = a(A000265(n)).
 * A055396(n)-1, and for even numbers: a(n) = a(A000265(n)).
 * @author Gregory Morse
 */
public class A268674 extends CachedSequence {

  /** Construct the sequence. */
  public A268674() {
    this(new EratosthenesFactorization());
  }

  private A268674(final EratosthenesFactorization model) {
    super(1, n -> model.shift(n.shiftRight(n.getLowestSetBit()), -1));
  }
}
