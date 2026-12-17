package irvine.oeis.a328;

import irvine.oeis.PrependSequence;
import irvine.oeis.a003.A003415;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328767 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where for n&gt;1, f(n) = [A003415(i), A328382(i)], and f(1) = 1.
 * @author Gregory Morse
 */
public class A328767 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328767() {
    super(1, new PrependSequence(new A003415().skip(2), -1), new PrependSequence(new A328382(), -1));
  }
}
