package irvine.oeis.a067;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A067163 A067151(n)/n.
 * @author Gregory Morse
 */
public class A067163 extends LambdaSequence {

  /** Construct the sequence. */
  public A067163() {
    super(5, n -> RegularPolygonRegions.count(Math.toIntExact(n), 4).divide(n));
  }
}
