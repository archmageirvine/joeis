package irvine.oeis.a067;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A067167 A067155(n)/n.
 * @author Gregory Morse
 */
public class A067167 extends LambdaSequence {

  /** Construct the sequence. */
  public A067167() {
    super(9, n -> RegularPolygonRegions.count(Math.toIntExact(n), 8).divide(n));
  }
}
