package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.SumRepresentationSequence;

/**
 * A306477 Number of ways to write n as C(w+2,2) + C(x+3,4) + C(y+5,6) + C(z+7,8) with w,x,y,z nonnegative integers, where C(m,k) denotes the binomial coefficient m!/(k!*(m-k)!).
 * @author Gregory Morse
 */
public class A306477 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A306477() {
    super(1,
      k -> Functions.TRIANGULAR.z(k.add(1)),
      k -> Binomial.binomial(k.add(3), 4),
      k -> Binomial.binomial(k.add(5), 6),
      k -> Binomial.binomial(k.add(7), 8));
  }
}
