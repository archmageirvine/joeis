package irvine.oeis.a378;

import irvine.oeis.a005.A005843;
import irvine.oeis.a336.A336835;

/**
 * A378985 Number of iterations of x -&gt; A003961(x) needed before the result is deficient, when starting from x = 2*n.
 * @author Gregory Morse
 */
public class A378985 extends A336835 {

  /** Construct the sequence. */
  public A378985() {
    super(new A005843().skip(), fs -> fs.sigma().compareTo(fs.product().multiply2()) < 0);
  }
}
