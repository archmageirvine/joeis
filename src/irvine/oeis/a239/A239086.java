package irvine.oeis.a239;

import irvine.oeis.GreedyDigitTriples;

/**
 * A239086 The sequence S = a(1), a(2), ... is defined by a(1)=1, if d,e,f are consecutive digits then we do not have d &lt; e = f, and S is always extended with the smallest integer not yet present in S.
 * @author Gregory Morse
 */
public class A239086 extends GreedyDigitTriples {

  /** Construct the sequence. */
  public A239086() {
    super((d, e) -> d < e, (e, f) -> e.equals(f));
  }
}
