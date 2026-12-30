package irvine.oeis.a190;

import irvine.oeis.Sequence;
import irvine.oeis.a001.A001951;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A190270 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^A001951(n), where A001951(n) = [n*sqrt(2)].
 * @author Gregory Morse
 */
public class A190270 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A190270() {
    this(new A001951().skip());
  }

  /**
   * Construct the sequence.
   * @param exponents exponents starting at index 1
   */
  protected A190270(final Sequence exponents) {
    super((k, s) -> RING.pow(s, exponents.next()));
  }
}
