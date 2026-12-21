package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A123608 Numbers k such that k, k+1 and 2*k+1 are composite.
 * @author Gregory Morse
 */
public class A123608 extends FilterSequence {

  /** Construct the sequence. */
  public A123608() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.isProbablePrime()) && (!n.add(1).isProbablePrime()) && (!n.multiply(2)
        .add(1).isProbablePrime()));
  }
}
