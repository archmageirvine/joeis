package irvine.oeis.a263;

import irvine.oeis.Combiner;
import irvine.oeis.a155.A155043;
import irvine.oeis.a262.A262904;

/**
 * A263254 If A262693(n) = 1, then a(n) = 0, otherwise a(n) = 1 + a(A049820(n)).
 * @author Gregory Morse
 */
public class A263254 extends Combiner {

  /** Construct the sequence. */
  public A263254() {
    super(0, new A155043(), new A262904(), SUBTRACT);
  }
}
