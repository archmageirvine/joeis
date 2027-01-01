package irvine.oeis.a115;

import irvine.oeis.FilterSequence;
import irvine.oeis.a116.A116883;

/**
 * A115036 Even terms of A116883.
 * @author Gregory Morse
 */
public class A115036 extends FilterSequence {

  /** Construct the sequence. */
  public A115036() {
    super(1, new A116883(), n -> n.isEven());
  }
}
