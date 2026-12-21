package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A216849 Integers n such that both 2*n^2 + 3*(n+2)^2 and 3*n^2 + 2*(n+2)^2 are prime.
 * @author Gregory Morse
 */
public class A216849 extends FilterSequence {

  /** Construct the sequence. */
  public A216849() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(2).multiply(2).add(n.add(2).pow(2).multiply(3)).isProbablePrime() && n.pow(2).multiply(3)
        .add(n.add(2).pow(2).multiply(2)).isProbablePrime());
  }
}
