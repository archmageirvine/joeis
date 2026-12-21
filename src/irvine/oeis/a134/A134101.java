package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A134101 Odd nonprimes such that the prior odd number is not a prime but the next odd number is a prime.
 * @author Gregory Morse
 */
public class A134101 extends FilterSequence {

  /** Construct the sequence. */
  public A134101() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(5)), n ->
      (!n.isProbablePrime()) && (!n.subtract(2).isProbablePrime()) && n.add(2).isProbablePrime());
  }
}
