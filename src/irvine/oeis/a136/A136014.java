package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A136014 Numbers n such that n*(n-1)-1 and n*(n+3)+1 are both prime.
 * @author Gregory Morse
 */
public class A136014 extends FilterSequence {

  /** Construct the sequence. */
  public A136014() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(n.subtract(1)).subtract(1).isProbablePrime() && n.multiply(n.add(3))
        .add(1).isProbablePrime());
  }
}
