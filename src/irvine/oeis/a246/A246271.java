package irvine.oeis.a246;

import irvine.oeis.a003.A003961;
import irvine.oeis.a336.A336835;

/**
 * A246271 Starting from A003961(n), the number of additional iterations of A003961 required for the result to be of the form 4k+1.
 * @author Gregory Morse
 */
public class A246271 extends A336835 {

  /** Construct the sequence. */
  public A246271() {
    super(new A003961(), fs -> fs.product().mod(4) == 1);
  }
}
