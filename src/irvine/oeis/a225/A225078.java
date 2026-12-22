package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A225078 Numbers n such that n^2+1 and (n+1)^2-2 are both prime.
 * @author Gregory Morse
 */
public class A225078 extends FilterSequence {

  /** Construct the sequence. */
  public A225078() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(2).add(1).isProbablePrime() && n.add(1).pow(2).subtract(2).isProbablePrime());
  }
}
