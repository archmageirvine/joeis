package irvine.oeis.a217;

import irvine.oeis.a145.A145349;

/**
 * A217794 G.f. satisfies: A(x/A(x)^3) = 1 + x*A(x)^2.
 * @author Gregory Morse
 */
public class A217794 extends A145349 {

  /** Construct the sequence. */
  public A217794() {
    super(5);
  }
}
