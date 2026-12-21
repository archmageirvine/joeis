package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A216918 Odd numbers with at least 3 distinct prime factors.
 * @author Gregory Morse
 */
public class A216918 extends FilterSequence {

  /** Construct the sequence. */
  public A216918() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> Functions.OMEGA.z(n).compareTo(Z.valueOf(3)) >= 0);
  }
}
