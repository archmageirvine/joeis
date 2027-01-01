package irvine.oeis.a343;

import irvine.oeis.a000.A000027;
import irvine.oeis.a336.A336835;

/**
 * A343222 Number of iterations of x -&gt; A003961(x) needed until A003415(x) &lt;= x, when starting from x=n, where A003415(x) gives the arithmetic derivative of x, and A003961 shifts its prime factorization one step towards the larger primes.
 * @author Gregory Morse
 */
public class A343222 extends A336835 {

  /** Construct the sequence. */
  public A343222() {
    super(new A000027(), fs -> fs.arithmeticDerivative().compareTo(fs.product()) <= 0);
  }
}
