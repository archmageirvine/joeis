package irvine.oeis.a067;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A067169 A067157(n)/n.
 * @author Gregory Morse
 */
public class A067169 extends LambdaSequence {

  /** Construct the sequence. */
  public A067169() {
    super(11, n -> RegularPolygonRegions.count(Math.toIntExact(n), 10).divide(n));
  }
}
