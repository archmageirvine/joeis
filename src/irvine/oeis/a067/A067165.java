package irvine.oeis.a067;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A067165 a(n) = A067153(n)/n.
 * @author Gregory Morse
 */
public class A067165 extends LambdaSequence {

  /** Construct the sequence. */
  public A067165() {
    super(7, n -> RegularPolygonRegions.count(Math.toIntExact(n), 6).divide(n));
  }
}
