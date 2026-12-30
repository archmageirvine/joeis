package irvine.oeis.a352;

import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a010.A010060;

/**
 * A352746 a(n) is the number of Lyndon factors of the Thue-Morse string of length n.
 * @author Gregory Morse
 */
public class A352746 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A352746() {
    super(0, new A010060(), false, false, Output.COUNT);
  }
}
