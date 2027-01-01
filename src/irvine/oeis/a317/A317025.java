package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.oeis.Combiner;

/**
 * A317025 a(n) = lcm(A317024(n), A317024(n+1)).
 * @author Gregory Morse
 */
public class A317025 extends Combiner {

  /** Construct the sequence. */
  public A317025() {
    super(1, new A317024(), new A317024().skip(1), Functions.LCM::z);
  }
}
