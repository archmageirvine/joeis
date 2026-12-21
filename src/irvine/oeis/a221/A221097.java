package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.oeis.a189.A189981;

/**
 * A221097 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} log(1 + x*A(x)^(3*n))^n/n!.
 * @author Gregory Morse
 */
public class A221097 extends A189981 {

  /** Construct the sequence. */
  public A221097() {
    super(3, Functions.STIRLING1);
  }
}
