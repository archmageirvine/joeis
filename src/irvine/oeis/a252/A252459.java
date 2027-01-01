package irvine.oeis.a252;

import irvine.oeis.a000.A000027;
import irvine.oeis.a336.A336835;

/**
 * A252459 a(n) = Number of iterations of A003961 starting from n which are needed before the result is one of the numbers in A251726. a(1) = 0 by convention.
 * @author Gregory Morse
 */
public class A252459 extends A336835 {

  /** Construct the sequence. */
  public A252459() {
    super(new A000027(), fs -> fs.product().isOne() || fs.largestPrimeFactor().compareTo(fs.leastPrimeFactor().square()) < 0);
  }
}
