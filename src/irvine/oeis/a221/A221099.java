package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.oeis.a189.A189981;

/**
 * A221099 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} log(1 + x*A(x)^(5*n))^n/n!.
 * @author Gregory Morse
 */
public class A221099 extends A189981 {

  /** Construct the sequence. */
  public A221099() {
    super(5, Functions.STIRLING1);
  }
}
