package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A268513 Numbers n such that bigomega(n) = bigomega(n*(n+1)+41).
 * @author Gregory Morse
 */
public class A268513 extends FilterSequence {

  /** Construct the sequence. */
  public A268513() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Functions.BIG_OMEGA.z(n.multiply(n.add(1)).add(41))));
  }
}
