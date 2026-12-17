package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A306959 The unique cycle of length 4 under iteration of the map x -&gt; A306958(x).
 * @author Georg Fischer
 */
public class A306959 extends FiniteSequence {

  /** Construct the sequence. */
  public A306959() {
    super(1, FINITE, new Z[0]);
    final A306958 map = new A306958();
    final Z start = Z.valueOf(756822);
    Z n = start;
    do {
      add(n);
      n = map.a(n);
    } while (!n.equals(start));
  }
}
