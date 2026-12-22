package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195613 Numbers n with property that n, 2n-1 and 2n+1 are composite.
 * @author Gregory Morse
 */
public class A195613 extends FilterSequence {

  /** Construct the sequence. */
  public A195613() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      (!n.multiply(2).subtract(1).isProbablePrime()) && (!n.isProbablePrime()) && (!n.multiply(2)
        .add(1).isProbablePrime()));
  }
}
