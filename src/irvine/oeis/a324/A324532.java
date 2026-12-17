package irvine.oeis.a324;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000120;
import irvine.oeis.a318.A318458;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324532 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A000120(n), A318458(n)] for all other numbers, except f(1) = 0.
 * @author Gregory Morse
 */
public class A324532 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324532() {
    super(1, new PrependSequence(new A000120().skip(2), -1), new PrependSequence(new A318458().skip(1), -1));
  }
}
