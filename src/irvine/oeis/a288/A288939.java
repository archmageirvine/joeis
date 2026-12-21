package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A288939 Nonprime numbers k such that k^6 + k^5 + k^4 + k^3 + k^2 + k + 1 is prime.
 * @author Gregory Morse
 */
public class A288939 extends FilterSequence {

  /** Construct the sequence. */
  public A288939() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      (!n.isProbablePrime()) && n.multiply(n.multiply(n.multiply(n.multiply(n.multiply(n.add(1)).add(1))
        .add(1)).add(1)).add(1)).add(1).isProbablePrime());
  }
}
