package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A212317 Numbers m such that both 3*2^m + 5 and 5*2^m + 3 are prime.
 * @author Gregory Morse
 */
public class A212317 extends FilterSequence {

  /** Construct the sequence. */
  public A212317() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(2).pow(n).multiply(5).add(3).isProbablePrime() && Z.valueOf(2).pow(n).multiply(3)
        .add(5).isProbablePrime());
  }
}
