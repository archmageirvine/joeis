package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A215751 Numbers n such that tau(4n+2)=tau(4n)-2, where tau=A000005 gives the number of divisors.
 * @author Gregory Morse
 */
public class A215751 extends FilterSequence {

  /** Construct the sequence. */
  public A215751() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n.multiply(4).add(2)).equals(Functions.SIGMA.z(0, n.multiply(4)).subtract(2)));
  }
}
