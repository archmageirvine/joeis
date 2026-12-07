package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A240755 Smallest prime which occurs in prime power factorization of A240751(n)! with exponent n.
 * @author Gregory Morse
 */
public class A240755 extends AbstractSequence {

  /** Construct the sequence. */
  public A240755() {
    super(1);
  }

  private final A240751 mA = new A240751();
  @Override
  public Z next() {
    mA.next();
    return mA.exponentPrime();
  }
}
