package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A277111 Lesser of twin primes P(k) and P(k+1) such that Sd(P(k)) + Sd(P(k+1)) = Sd(k) + Sd(k+1), where Sd(x) is the sum of digits of x.
 * @author Gregory Morse
 */
public class A277111 extends FilterSequence {

  /** Construct the sequence. */
  public A277111() {
    super(1, new A000040(), (k, n) -> n.add(2).isProbablePrime()
      && Functions.DIGIT_SUM.l(n) + Functions.DIGIT_SUM.l(n.add(2)) == Functions.DIGIT_SUM.l(k) + Functions.DIGIT_SUM.l(k + 1));
  }
}
