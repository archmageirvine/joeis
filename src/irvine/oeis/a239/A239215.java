package irvine.oeis.a239;

import irvine.oeis.GreedyDigitTriples;

/**
 * A239215 The sequence S = a(1), a(2), ... is defined by a(1)=1, if d,e,f are consecutive digits then we do not have d &gt;= e &gt; f, and S is always extended with the smallest integer not yet present in S.
 * @author Gregory Morse
 */
public class A239215 extends GreedyDigitTriples {

  /** Construct the sequence. */
  public A239215() {
    super((d, e) -> d >= e, (e, f) -> e > f);
  }
}
