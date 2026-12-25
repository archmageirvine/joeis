package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.WeightedMatchingSequence;

/**
 * A354865 a(n) is the hafnian of the 2n X 2n symmetric matrix whose element M_{i,j} equals phi(abs(i-j)).
 * @author Gregory Morse
 */
public class A354865 extends WeightedMatchingSequence {

  /** Construct the sequence. */
  public A354865() {
    super(0);
  }

  @Override
  protected Z weight(final int size, final int i, final int j) {
    return Functions.PHI.z(j - i);
  }
}
