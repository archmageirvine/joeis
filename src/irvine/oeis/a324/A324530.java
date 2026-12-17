package irvine.oeis.a324;

import irvine.oeis.PrependSequence;
import irvine.oeis.a033.A033879;
import irvine.oeis.a318.A318458;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324530 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A033879(n), A318458(n)] for all other numbers, except f(1) = -1.
 * @author Gregory Morse
 */
public class A324530 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324530() {
    super(1, new PrependSequence(new A033879().skip(1), -1), new PrependSequence(new A318458().skip(1), -1));
  }
}
