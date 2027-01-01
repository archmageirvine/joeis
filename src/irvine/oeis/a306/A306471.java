package irvine.oeis.a306;

import irvine.math.z.Binomial;
import irvine.oeis.SumRepresentationSequence;

/**
 * A306471 Number of ways to write n as C(2w+1,2) + C(x+2,3) + C(y+3,4) + C(z+4,5) with w,x,y,z nonnegative integers, where C(n,k) denotes the binomial coefficient n!/(k!*(n-k)!).
 * @author Gregory Morse
 */
public class A306471 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A306471() {
    super(0,
      k -> k.multiply(k.multiply2().add(1)),
      k -> Binomial.binomial(k.add(2), 3),
      k -> Binomial.binomial(k.add(3), 4),
      k -> Binomial.binomial(k.add(4), 5));
  }
}
