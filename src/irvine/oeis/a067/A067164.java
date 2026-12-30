package irvine.oeis.a067;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RegularPolygonRegions;

/**
 * A067164 A067152(n)/n.
 * @author Gregory Morse
 */
public class A067164 extends LambdaSequence {

  /** Construct the sequence. */
  public A067164() {
    super(6, n -> RegularPolygonRegions.count(Math.toIntExact(n), 5).divide(n));
  }
}
