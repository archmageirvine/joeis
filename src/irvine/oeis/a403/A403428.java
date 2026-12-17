package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a002.A002107;
import irvine.oeis.a058.A058550;

/**
 * A403428 Expansion of Product_{k&gt;=1} (1 - x^k)^2 * E_4(x)^2 * E_6(x).
 * @author Gregory Morse
 */
public class A403428 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403428() {
    super(new A002107(), new A058550());
  }
}
