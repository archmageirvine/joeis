package irvine.oeis.a233;

import irvine.oeis.a047.A047778;
import irvine.oeis.a267.A267508;

/**
 * A233568 a(n) is number in A114994 which c-equivalent to c-factorial of n (A047778).
 * @author Gregory Morse
 */
public class A233568 extends A267508 {

  /** Construct the sequence. */
  public A233568() {
    super(1, new A047778());
  }
}
