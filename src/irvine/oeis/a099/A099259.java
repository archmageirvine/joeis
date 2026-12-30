package irvine.oeis.a099;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000960;
import irvine.oeis.a100.A100287;

/**
 * A099259 A100287(n+1) - A000960(n).
 * @author Gregory Morse
 */
public class A099259 extends Combiner {

  /** Construct the sequence. */
  public A099259() {
    super(1, new A100287().skip(), new A000960(), SUBTRACT);
  }
}
