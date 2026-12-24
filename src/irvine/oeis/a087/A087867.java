package irvine.oeis.a087;

import irvine.oeis.a000.A000959;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087867 a(n) = A000959(n)^2 - 79*A000959(n) + 1601.
 * @author Sean A. Irvine
 */
public class A087867 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087867() {
    super(1, new A000959(), n -> n.subtract(79).multiply(n).add(1601));
  }
}
