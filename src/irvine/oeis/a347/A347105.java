package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347105 a(n) is the greatest sum of the digital roots of the individual factorizations of n.
 * @author Gregory Morse
 */
public class A347105 extends LambdaSequence {

  /** Construct the sequence. */
  public A347105() {
    super(1, n -> n == 1 ? Z.ONE : FactorizationProfile.reduce(Z.valueOf(n),
      f -> f.stream().map(Functions.DIGIT_SUM_ROOT::z).reduce(Z.ZERO, Z::add), Z::max));
  }
}
