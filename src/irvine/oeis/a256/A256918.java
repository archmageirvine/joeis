package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a257.A257218;

/**
 * A256918 Greatest common divisors of adjacent terms in A257218.
 * @author Gregory Morse
 */
public class A256918 extends Sequence1 {

  private final A257218 mSeq = new A257218();

  /** Construct the sequence. */
  public A256918() {
    mSeq.next();
  }

  @Override
  public Z next() {
    mSeq.next();
    return Z.valueOf(mSeq.gcd());
  }
}
