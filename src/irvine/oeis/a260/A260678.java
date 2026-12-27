package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260678 Numbers n&gt;0 for which n+(17-n)^2 is not prime.
 * @author Gregory Morse
 */
public class A260678 extends FilterSequence {

  /** Construct the sequence. */
  public A260678() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.add(Z.valueOf(17).subtract(n).square()).isProbablePrime());
  }
}
