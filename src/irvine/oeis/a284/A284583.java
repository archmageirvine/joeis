package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.oeis.Combiner;
import irvine.oeis.a227.A227349;
import irvine.oeis.a227.A227350;

/**
 * A284583 a(n) = lcm(A227349(n), A227350(n)).
 * @author Gregory Morse
 */
public class A284583 extends Combiner {

  /** Construct the sequence. */
  public A284583() {
    super(0, new A227349(), new A227350(), Functions.LCM::z);
  }
}
