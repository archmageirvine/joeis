package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A134099 Odd nonprimes np such that np-2 is a prime number but np+2 is not.
 * @author Gregory Morse
 */
public class A134099 extends FilterSequence {

  /** Construct the sequence. */
  public A134099() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(5)), n ->
      (!n.isProbablePrime()) && n.subtract(2).isProbablePrime() && (!n.add(2).isProbablePrime()));
  }
}
