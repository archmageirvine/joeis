package irvine.oeis.a197;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;
import irvine.oeis.recur.CoprimePairSums;

/**
 * A197629 Number of ways to write n as the sum of two coprime, squarefree, composite, positive integers.
 * @author Gregory Morse
 */
public class A197629 extends CoprimePairSums {

  /** Construct the sequence. */
  public A197629() {
    super(1, new FilterSequence(1, new A005117(), k -> k.compareTo(Z.ONE) > 0 && !k.isProbablePrime()));
  }
}
