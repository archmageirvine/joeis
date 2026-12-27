package irvine.oeis.a116;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116214 Numbers k such that both k*(k+2)-(k+1) and k*(k+2)+(k+1) are primes.
 * @author Gregory Morse
 */
public class A116214 extends FilterSequence {

  /** Construct the sequence. */
  public A116214() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().add(n).subtract(1).isProbablePrime() && n.square().add(n.multiply(3))
        .add(1).isProbablePrime());
  }
}
