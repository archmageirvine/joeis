package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.recur.WeightedMatchingSequence;

/**
 * A358160 a(n) is the hafnian of the 2n X 2n symmetric matrix defined by M[i,j] = i*j - floor(i*j/3).
 * @author Gregory Morse
 */
public class A358160 extends WeightedMatchingSequence {

  /** Construct the sequence. */
  public A358160() {
    super(0);
  }

  @Override
  protected Z weight(final int size, final int i, final int j) {
    return Z.valueOf((long) i * j - (long) i * j / 3);
  }
}
