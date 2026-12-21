package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.oeis.a189.A189981;

/**
 * A221098 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} log(1 + x*A(x)^(4*n))^n/n!.
 * @author Gregory Morse
 */
public class A221098 extends A189981 {

  /** Construct the sequence. */
  public A221098() {
    super(4, Functions.STIRLING1);
  }
}
