package irvine.oeis.a141;

import irvine.oeis.QuotientSequence;
import irvine.oeis.a027.A027760;

/**
 * A141517 A141498(n)/A027760(n).
 * @author Gregory Morse
 */
public class A141517 extends QuotientSequence {

  /** Construct the sequence. */
  public A141517() {
    super(1, new A141498(), new A027760());
  }
}
