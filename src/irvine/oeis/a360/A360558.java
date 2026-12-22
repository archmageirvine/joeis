package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A360558 Numbers whose multiset of prime factors (or indices, see A112798) has more adjacent equalities (or parts that have appeared before) than distinct parts.
 * @author Gregory Morse
 */
public class A360558 extends FilterSequence {

  /** Construct the sequence. */
  public A360558() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n).compareTo(Functions.OMEGA.z(n).multiply(2)) > 0);
  }
}
