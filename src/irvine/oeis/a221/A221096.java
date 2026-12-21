package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.oeis.a189.A189981;

/**
 * A221096 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} log(1 + x*A(x)^(2*n))^n/n!.
 * @author Gregory Morse
 */
public class A221096 extends A189981 {

  /** Construct the sequence. */
  public A221096() {
    super(2, Functions.STIRLING1);
  }
}
