package irvine.oeis.a099;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000960;
import irvine.oeis.a100.A100287;

/**
 * A099264 A000960(n) - A100287(n).
 * @author Gregory Morse
 */
public class A099264 extends Combiner {

  /** Construct the sequence. */
  public A099264() {
    super(1, new A000960(), new A100287(), SUBTRACT);
  }
}
