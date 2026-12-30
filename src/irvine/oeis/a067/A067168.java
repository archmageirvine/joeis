package irvine.oeis.a067;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A067168 A067156(n)/n.
 * @author Gregory Morse
 */
public class A067168 extends LambdaSequence {

  /** Construct the sequence. */
  public A067168() {
    super(10, n -> RegularPolygonRegions.count(Math.toIntExact(n), 9).divide(n));
  }
}
