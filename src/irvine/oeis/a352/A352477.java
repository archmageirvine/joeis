package irvine.oeis.a352;

import irvine.oeis.Combiner;
import irvine.oeis.a261.A261724;
import irvine.oeis.a350.A350286;

/**
 * A352477 a(n) is the number of different ways to partition the set of vertices of a convex n-gon into 4 intersecting polygons.
 * @author Gregory Morse
 */
public class A352477 extends Combiner {

  /** Construct the sequence. */
  public A352477() {
    super(12, new A261724(), new A350286().skip(1), Combiner.SUBTRACT);
  }
}
