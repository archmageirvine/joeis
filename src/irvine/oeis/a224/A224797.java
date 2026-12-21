package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.oeis.a189.A189981;

/**
 * A224797 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} (exp(x*A(x)^n) - 1)^n / n!.
 * @author Gregory Morse
 */
public class A224797 extends A189981 {

  /** Construct the sequence. */
  public A224797() {
    super(1, Functions.STIRLING2);
  }
}
