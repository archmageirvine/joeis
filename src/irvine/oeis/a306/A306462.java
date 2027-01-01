package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.SumRepresentationSequence;

/**
 * A306462 Number of ways to write n as C(2w,2) + C(x+2,3) + C(y+3,4) + C(z+4,5), where C(n,k) denotes the binomial coefficient n!/(k!*(n-k)!), w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A306462 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A306462() {
    super(1,
      k -> Functions.HEXAGONAL.z(k.add(1)),
      k -> Binomial.binomial(k.add(2), 3),
      k -> Binomial.binomial(k.add(3), 4),
      k -> Binomial.binomial(k.add(4), 5));
  }
}
