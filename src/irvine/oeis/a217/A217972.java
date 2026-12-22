package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A217972 Numbers n such that n^8 + 1 and (n + 2)^8 + 1 are both prime.
 * @author Gregory Morse
 */
public class A217972 extends FilterSequence {

  /** Construct the sequence. */
  public A217972() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.pow(8).add(1).isProbablePrime() && n.add(2).pow(8).add(1).isProbablePrime());
  }
}
