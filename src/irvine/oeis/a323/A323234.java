package irvine.oeis.a323;

import irvine.oeis.a053.A053645;
import irvine.oeis.a079.A079944;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323234 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(1) = 0, and for n &gt; 1, f(n) = ordered pair [A053645(n), A079944(n-2)], where A053645(n) gives n without its most significant bit, while A079944(n-2) gives the second most significant bit of n.
 * @author Gregory Morse
 */
public class A323234 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323234() {
    super(1, new A053645(), new A079944().prepend(-1));
  }
}
