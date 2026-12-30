package irvine.oeis.a067;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A067166 A067154(n)/n.
 * @author Gregory Morse
 */
public class A067166 extends LambdaSequence {

  /** Construct the sequence. */
  public A067166() {
    super(8, n -> RegularPolygonRegions.count(Math.toIntExact(n), 7).divide(n));
  }
}
