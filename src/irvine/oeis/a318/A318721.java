package irvine.oeis.a318;

import java.util.HashSet;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318721 Number of strict relatively prime factorizations of n.
 * @author Gregory Morse
 */
public class A318721 extends LambdaSequence {

  /** Construct the sequence. */
  public A318721() {
    super(1, n -> FactorizationProfile.sum(Z.valueOf(n), f ->
      f.isEmpty() || (new HashSet<>(f).size() == f.size() && f.stream().reduce(Z.ZERO, Z::gcd).isOne()) ? Z.ONE : Z.ZERO));
  }
}
