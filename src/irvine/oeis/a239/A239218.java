package irvine.oeis.a239;

import irvine.oeis.GreedyDigitTriples;

/**
 * A239218 The sequence S = a(1), a(2), ... is defined by a(1)=1, if d,e,f are consecutive digits then we do not have d = e &lt; f, and S is always extended with the smallest integer not yet present in S.
 * @author Gregory Morse
 */
public class A239218 extends GreedyDigitTriples {

  /** Construct the sequence. */
  public A239218() {
    super((d, e) -> d.equals(e), (e, f) -> e < f);
  }
}
